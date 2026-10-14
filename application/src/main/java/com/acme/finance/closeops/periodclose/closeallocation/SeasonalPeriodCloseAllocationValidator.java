package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal period close allocation. */
public record SeasonalPeriodCloseAllocationValidator(List<SeasonalPeriodCloseAllocationRule> rules) {
    public List<String> validate(SeasonalPeriodCloseAllocation item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPeriodCloseAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPeriodCloseAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPeriodCloseAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPeriodCloseAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
