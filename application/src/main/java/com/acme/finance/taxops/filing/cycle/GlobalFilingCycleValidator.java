package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global filing cycle. */
public record GlobalFilingCycleValidator(List<GlobalFilingCycleRule> rules) {
    public List<String> validate(GlobalFilingCycle item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFilingCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFilingCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFilingCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFilingCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
