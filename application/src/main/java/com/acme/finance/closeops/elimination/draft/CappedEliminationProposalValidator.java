package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped elimination proposal. */
public record CappedEliminationProposalValidator(List<CappedEliminationProposalRule> rules) {
    public List<String> validate(CappedEliminationProposal item) {
        List<String> problems = new ArrayList<>();
        for (CappedEliminationProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedEliminationProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedEliminationProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedEliminationProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
