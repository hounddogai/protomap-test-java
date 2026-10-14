package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template score. */
public record TemplateScoreValidator(List<TemplateScoreRule> rules) {
    public List<String> validate(TemplateScore item) {
        List<String> problems = new ArrayList<>();
        for (TemplateScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
