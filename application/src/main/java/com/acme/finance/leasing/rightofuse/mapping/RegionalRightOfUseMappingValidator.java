package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional right of use mapping. */
public record RegionalRightOfUseMappingValidator(List<RegionalRightOfUseMappingRule> rules) {
    public List<String> validate(RegionalRightOfUseMapping item) {
        List<String> problems = new ArrayList<>();
        for (RegionalRightOfUseMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalRightOfUseMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalRightOfUseMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalRightOfUseMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
