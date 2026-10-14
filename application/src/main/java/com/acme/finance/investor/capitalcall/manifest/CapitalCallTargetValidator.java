package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call target. */
public record CapitalCallTargetValidator(List<CapitalCallTargetRule> rules) {
    public List<String> validate(CapitalCallTarget item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
