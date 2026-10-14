package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal window. */
public record RenewalWindowValidator(List<RenewalWindowRule> rules) {
    public List<String> validate(RenewalWindow item) {
        List<String> problems = new ArrayList<>();
        for (RenewalWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
