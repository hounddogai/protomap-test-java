package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version ledger. */
public record PlanVersionLedgerValidator(List<PlanVersionLedgerRule> rules) {
    public List<String> validate(PlanVersionLedger item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
