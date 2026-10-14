package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending lease proposal. */
public record PendingLeaseProposalValidator(List<PendingLeaseProposalRule> rules) {
    public List<String> validate(PendingLeaseProposal item) {
        List<String> problems = new ArrayList<>();
        for (PendingLeaseProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingLeaseProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingLeaseProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingLeaseProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
