package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling nav window. */
public record RollingNavWindowValidator(List<RollingNavWindowRule> rules) {
    public List<String> validate(RollingNavWindow item) {
        List<String> problems = new ArrayList<>();
        for (RollingNavWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingNavWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingNavWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingNavWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
