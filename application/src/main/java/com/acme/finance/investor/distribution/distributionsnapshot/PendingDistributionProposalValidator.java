package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending distribution proposal. */
public record PendingDistributionProposalValidator(List<PendingDistributionProposalRule> rules) {
    public List<String> validate(PendingDistributionProposal item) {
        List<String> problems = new ArrayList<>();
        for (PendingDistributionProposalRule rule : rules) {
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

    public void requireValid(PendingDistributionProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingDistributionProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingDistributionProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
