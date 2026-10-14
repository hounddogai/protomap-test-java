package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered consolidation proposal. */
public record TieredConsolidationProposalValidator(List<TieredConsolidationProposalRule> rules) {
    public List<String> validate(TieredConsolidationProposal item) {
        List<String> problems = new ArrayList<>();
        for (TieredConsolidationProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredConsolidationProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredConsolidationProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredConsolidationProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
