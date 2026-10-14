package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global commitment proposal. */
public record GlobalCommitmentProposalValidator(List<GlobalCommitmentProposalRule> rules) {
    public List<String> validate(GlobalCommitmentProposal item) {
        List<String> problems = new ArrayList<>();
        for (GlobalCommitmentProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalCommitmentProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalCommitmentProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalCommitmentProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
