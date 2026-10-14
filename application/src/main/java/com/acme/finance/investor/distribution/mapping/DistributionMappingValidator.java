package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution mapping. */
public record DistributionMappingValidator(List<DistributionMappingRule> rules) {
    public List<String> validate(DistributionMapping item) {
        List<String> problems = new ArrayList<>();
        for (DistributionMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
