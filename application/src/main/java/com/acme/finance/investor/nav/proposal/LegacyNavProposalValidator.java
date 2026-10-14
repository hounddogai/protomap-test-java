package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy nav proposal. */
public record LegacyNavProposalValidator(List<LegacyNavProposalRule> rules) {
    public List<String> validate(LegacyNavProposal item) {
        List<String> problems = new ArrayList<>();
        for (LegacyNavProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyNavProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyNavProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyNavProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
