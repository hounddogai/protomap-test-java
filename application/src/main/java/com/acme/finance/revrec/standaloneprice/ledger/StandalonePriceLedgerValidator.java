package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price ledger. */
public record StandalonePriceLedgerValidator(List<StandalonePriceLedgerRule> rules) {
    public List<String> validate(StandalonePriceLedger item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
