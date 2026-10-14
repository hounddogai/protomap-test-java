package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return ledger. */
public record StatutoryReturnLedgerValidator(List<StatutoryReturnLedgerRule> rules) {
    public List<String> validate(StatutoryReturnLedger item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
