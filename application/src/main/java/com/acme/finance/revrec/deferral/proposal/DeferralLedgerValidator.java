package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral ledger. */
public record DeferralLedgerValidator(List<DeferralLedgerRule> rules) {
    public List<String> validate(DeferralLedger item) {
        List<String> problems = new ArrayList<>();
        for (DeferralLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
