package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered statutory return allocation. */
public record TieredStatutoryReturnAllocationValidator(List<TieredStatutoryReturnAllocationRule> rules) {
    public List<String> validate(TieredStatutoryReturnAllocation item) {
        List<String> problems = new ArrayList<>();
        for (TieredStatutoryReturnAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredStatutoryReturnAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredStatutoryReturnAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredStatutoryReturnAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
