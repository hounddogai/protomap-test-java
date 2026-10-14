package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant ledger. */
public record CovenantLedgerValidator(List<CovenantLedgerRule> rules) {
    public List<String> validate(CovenantLedger item) {
        List<String> problems = new ArrayList<>();
        for (CovenantLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
