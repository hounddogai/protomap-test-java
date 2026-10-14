package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line ledger. */
public record CreditLineLedgerValidator(List<CreditLineLedgerRule> rules) {
    public List<String> validate(CreditLineLedger item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
