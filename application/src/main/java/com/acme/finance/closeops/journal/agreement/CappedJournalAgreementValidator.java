package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped journal agreement. */
public record CappedJournalAgreementValidator(List<CappedJournalAgreementRule> rules) {
    public List<String> validate(CappedJournalAgreement item) {
        List<String> problems = new ArrayList<>();
        for (CappedJournalAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedJournalAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedJournalAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedJournalAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
