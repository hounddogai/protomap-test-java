package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict plan version ledger. */
public record StrictPlanVersionLedgerValidator(List<StrictPlanVersionLedgerRule> rules) {
    public List<String> validate(StrictPlanVersionLedger item) {
        List<String> problems = new ArrayList<>();
        for (StrictPlanVersionLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPlanVersionLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPlanVersionLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPlanVersionLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
