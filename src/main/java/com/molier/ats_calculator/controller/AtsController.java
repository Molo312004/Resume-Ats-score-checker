package com.molier.ats_calculator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.molier.ats_calculator.service.ResumeParserService;

@RestController
@RequestMapping("/api/ats")
public class AtsController {
    private final ResumeParserService parserService;

    public AtsController(ResumeParserService parserService){
        this.parserService = parserService;
    }

    @PostMapping("/parse-resume")
    public String parseResume(@RequestParam("resume") MultipartFile resume){
        return parserService.extractText(resume);
    }
}
