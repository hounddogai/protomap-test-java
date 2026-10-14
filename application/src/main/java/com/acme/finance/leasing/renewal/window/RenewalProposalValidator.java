package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal proposal. */
public record RenewalProposalValidator(List<RenewalProposalRule> rules) {
    public List<String> validate(RenewalProposal item) {
        List<String> problems = new ArrayList<>();
        for (RenewalProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
