package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal elimination ledger. */
public record SeasonalEliminationLedgerValidator(List<SeasonalEliminationLedgerRule> rules) {
    public List<String> validate(SeasonalEliminationLedger item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalEliminationLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalEliminationLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalEliminationLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalEliminationLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
