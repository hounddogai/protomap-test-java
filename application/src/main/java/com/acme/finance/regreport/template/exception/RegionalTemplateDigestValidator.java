package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional template digest. */
public record RegionalTemplateDigestValidator(List<RegionalTemplateDigestRule> rules) {
    public List<String> validate(RegionalTemplateDigest item) {
        List<String> problems = new ArrayList<>();
        for (RegionalTemplateDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalTemplateDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalTemplateDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalTemplateDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
