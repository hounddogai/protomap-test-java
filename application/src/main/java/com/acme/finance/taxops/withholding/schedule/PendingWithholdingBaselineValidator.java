package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending withholding baseline. */
public record PendingWithholdingBaselineValidator(List<PendingWithholdingBaselineRule> rules) {
    public List<String> validate(PendingWithholdingBaseline item) {
        List<String> problems = new ArrayList<>();
        for (PendingWithholdingBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingWithholdingBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingWithholdingBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingWithholdingBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
