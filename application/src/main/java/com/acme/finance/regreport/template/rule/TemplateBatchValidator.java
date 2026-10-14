package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template batch. */
public record TemplateBatchValidator(List<TemplateBatchRule> rules) {
    public List<String> validate(TemplateBatch item) {
        List<String> problems = new ArrayList<>();
        for (TemplateBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
