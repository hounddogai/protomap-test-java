package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict template score. */
public record StrictTemplateScoreValidator(List<StrictTemplateScoreRule> rules) {
    public List<String> validate(StrictTemplateScore item) {
        List<String> problems = new ArrayList<>();
        for (StrictTemplateScoreRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StrictTemplateScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictTemplateScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictTemplateScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
