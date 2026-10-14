package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global renewal proposal. */
public record GlobalRenewalProposalValidator(List<GlobalRenewalProposalRule> rules) {
    public List<String> validate(GlobalRenewalProposal item) {
        List<String> problems = new ArrayList<>();
        for (GlobalRenewalProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalRenewalProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalRenewalProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalRenewalProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
