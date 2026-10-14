package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment agreement. */
public record CommitmentAgreementValidator(List<CommitmentAgreementRule> rules) {
    public List<String> validate(CommitmentAgreement item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
