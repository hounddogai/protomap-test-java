package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending amortization template. */
public record PendingAmortizationTemplateValidator(List<PendingAmortizationTemplateRule> rules) {
    public List<String> validate(PendingAmortizationTemplate item) {
        List<String> problems = new ArrayList<>();
        for (PendingAmortizationTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingAmortizationTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingAmortizationTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingAmortizationTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
