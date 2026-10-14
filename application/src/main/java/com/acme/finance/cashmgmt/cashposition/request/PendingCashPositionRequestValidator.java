package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending cash position request. */
public record PendingCashPositionRequestValidator(List<PendingCashPositionRequestRule> rules) {
    public List<String> validate(PendingCashPositionRequest item) {
        List<String> problems = new ArrayList<>();
        for (PendingCashPositionRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCashPositionRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCashPositionRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCashPositionRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
