package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination quota. */
public record EliminationQuotaValidator(List<EliminationQuotaRule> rules) {
    public List<String> validate(EliminationQuota item) {
        List<String> problems = new ArrayList<>();
        for (EliminationQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
