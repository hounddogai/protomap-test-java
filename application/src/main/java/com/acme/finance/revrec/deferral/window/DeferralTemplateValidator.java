package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral template. */
public record DeferralTemplateValidator(List<DeferralTemplateRule> rules) {
    public List<String> validate(DeferralTemplate item) {
        List<String> problems = new ArrayList<>();
        for (DeferralTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
