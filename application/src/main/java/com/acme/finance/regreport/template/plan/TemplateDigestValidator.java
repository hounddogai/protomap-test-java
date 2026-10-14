package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template digest. */
public record TemplateDigestValidator(List<TemplateDigestRule> rules) {
    public List<String> validate(TemplateDigest item) {
        List<String> problems = new ArrayList<>();
        for (TemplateDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
