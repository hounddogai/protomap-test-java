package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call mapping. */
public record CapitalCallMappingValidator(List<CapitalCallMappingRule> rules) {
    public List<String> validate(CapitalCallMapping item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
