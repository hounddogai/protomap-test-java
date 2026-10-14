package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position segment. */
public record CashPositionSegmentValidator(List<CashPositionSegmentRule> rules) {
    public List<String> validate(CashPositionSegment item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
