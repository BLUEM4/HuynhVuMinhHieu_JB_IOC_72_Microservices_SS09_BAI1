package com.pharmacy.service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class BranchInfoController {

    @Value("${app.branch-name}")
    private String branchName;

    @Value("${app.hotline}")
    private String hotline;

    @GetMapping("/api/v1/branch-info")
    public Map<String, String> branchInfo() {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("branchName", branchName);
        result.put("hotline", hotline);
        return result;
    }
}
