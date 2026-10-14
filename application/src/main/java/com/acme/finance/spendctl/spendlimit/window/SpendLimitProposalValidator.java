package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit proposal. */
public record SpendLimitProposalValidator(List<SpendLimitProposalRule> rules) {
    public List<String> validate(SpendLimitProposal item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
