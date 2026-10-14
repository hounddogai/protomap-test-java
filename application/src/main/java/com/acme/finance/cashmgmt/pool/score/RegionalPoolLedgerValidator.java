package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional pool ledger. */
public record RegionalPoolLedgerValidator(List<RegionalPoolLedgerRule> rules) {
    public List<String> validate(RegionalPoolLedger item) {
        List<String> problems = new ArrayList<>();
        for (RegionalPoolLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalPoolLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalPoolLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalPoolLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
