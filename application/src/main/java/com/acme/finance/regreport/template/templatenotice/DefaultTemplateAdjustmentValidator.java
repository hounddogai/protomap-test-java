package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default template adjustment. */
public record DefaultTemplateAdjustmentValidator(List<DefaultTemplateAdjustmentRule> rules) {
    public List<String> validate(DefaultTemplateAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTemplateAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTemplateAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTemplateAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTemplateAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
