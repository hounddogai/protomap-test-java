package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line proposal. */
public record CreditLineProposalValidator(List<CreditLineProposalRule> rules) {
    public List<String> validate(CreditLineProposal item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
