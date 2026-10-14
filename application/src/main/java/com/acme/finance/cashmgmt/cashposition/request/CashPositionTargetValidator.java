package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position target. */
public record CashPositionTargetValidator(List<CashPositionTargetRule> rules) {
    public List<String> validate(CashPositionTarget item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
