package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot ledger. */
public record TaxLotLedgerValidator(List<TaxLotLedgerRule> rules) {
    public List<String> validate(TaxLotLedger item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
