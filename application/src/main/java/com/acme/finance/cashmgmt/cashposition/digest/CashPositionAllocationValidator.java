package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position allocation. */
public record CashPositionAllocationValidator(List<CashPositionAllocationRule> rules) {
    public List<String> validate(CashPositionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
