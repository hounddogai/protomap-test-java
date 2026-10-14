package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global capital call mapping. */
public record GlobalCapitalCallMappingValidator(List<GlobalCapitalCallMappingRule> rules) {
    public List<String> validate(GlobalCapitalCallMapping item) {
        List<String> problems = new ArrayList<>();
        for (GlobalCapitalCallMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalCapitalCallMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalCapitalCallMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalCapitalCallMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
