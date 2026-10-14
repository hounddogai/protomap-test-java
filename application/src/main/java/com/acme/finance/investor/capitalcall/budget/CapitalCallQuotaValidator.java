package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call quota. */
public record CapitalCallQuotaValidator(List<CapitalCallQuotaRule> rules) {
    public List<String> validate(CapitalCallQuota item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
