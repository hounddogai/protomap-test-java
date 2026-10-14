package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return proposal. */
public record StatutoryReturnProposalValidator(List<StatutoryReturnProposalRule> rules) {
    public List<String> validate(StatutoryReturnProposal item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
