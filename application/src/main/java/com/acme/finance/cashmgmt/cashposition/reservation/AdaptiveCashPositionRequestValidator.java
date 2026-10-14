package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive cash position request. */
public record AdaptiveCashPositionRequestValidator(List<AdaptiveCashPositionRequestRule> rules) {
    public List<String> validate(AdaptiveCashPositionRequest item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveCashPositionRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveCashPositionRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveCashPositionRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveCashPositionRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
