package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position quota. */
public record CashPositionQuotaValidator(List<CashPositionQuotaRule> rules) {
    public List<String> validate(CashPositionQuota item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
