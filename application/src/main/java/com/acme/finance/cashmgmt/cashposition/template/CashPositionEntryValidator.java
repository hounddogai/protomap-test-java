package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position entry. */
public record CashPositionEntryValidator(List<CashPositionEntryRule> rules) {
    public List<String> validate(CashPositionEntry item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
