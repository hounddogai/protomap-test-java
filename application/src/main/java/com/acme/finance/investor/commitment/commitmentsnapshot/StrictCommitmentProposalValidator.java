package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict commitment proposal. */
public record StrictCommitmentProposalValidator(List<StrictCommitmentProposalRule> rules) {
    public List<String> validate(StrictCommitmentProposal item) {
        List<String> problems = new ArrayList<>();
        for (StrictCommitmentProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictCommitmentProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictCommitmentProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictCommitmentProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
