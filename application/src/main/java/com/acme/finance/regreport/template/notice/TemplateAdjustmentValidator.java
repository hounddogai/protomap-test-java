package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template adjustment. */
public record TemplateAdjustmentValidator(List<TemplateAdjustmentRule> rules) {
    public List<String> validate(TemplateAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (TemplateAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
