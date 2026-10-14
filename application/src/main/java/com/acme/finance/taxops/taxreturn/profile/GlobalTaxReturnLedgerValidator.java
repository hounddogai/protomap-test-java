package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global tax return ledger. */
public record GlobalTaxReturnLedgerValidator(List<GlobalTaxReturnLedgerRule> rules) {
    public List<String> validate(GlobalTaxReturnLedger item) {
        List<String> problems = new ArrayList<>();
        for (GlobalTaxReturnLedgerRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(GlobalTaxReturnLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalTaxReturnLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalTaxReturnLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
