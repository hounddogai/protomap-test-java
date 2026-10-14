package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling credit line proposal. */
public record RollingCreditLineProposalValidator(List<RollingCreditLineProposalRule> rules) {
    public List<String> validate(RollingCreditLineProposal item) {
        List<String> problems = new ArrayList<>();
        for (RollingCreditLineProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingCreditLineProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingCreditLineProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingCreditLineProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
