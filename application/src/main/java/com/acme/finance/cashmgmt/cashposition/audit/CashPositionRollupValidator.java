package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position rollup. */
public record CashPositionRollupValidator(List<CashPositionRollupRule> rules) {
    public List<String> validate(CashPositionRollup item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
