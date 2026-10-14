package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position digest. */
public record CashPositionDigestValidator(List<CashPositionDigestRule> rules) {
    public List<String> validate(CashPositionDigest item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
