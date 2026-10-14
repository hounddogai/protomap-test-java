package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease proposal. */
public record LeaseProposalValidator(List<LeaseProposalRule> rules) {
    public List<String> validate(LeaseProposal item) {
        List<String> problems = new ArrayList<>();
        for (LeaseProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
