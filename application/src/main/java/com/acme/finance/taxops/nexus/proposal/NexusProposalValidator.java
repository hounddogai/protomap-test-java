package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus proposal. */
public record NexusProposalValidator(List<NexusProposalRule> rules) {
    public List<String> validate(NexusProposal item) {
        List<String> problems = new ArrayList<>();
        for (NexusProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
