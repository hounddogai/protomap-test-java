package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global consolidation claim. */
public record GlobalConsolidationClaimValidator(List<GlobalConsolidationClaimRule> rules) {
    public List<String> validate(GlobalConsolidationClaim item) {
        List<String> problems = new ArrayList<>();
        for (GlobalConsolidationClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalConsolidationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalConsolidationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalConsolidationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
