package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted driver proposal. */
public record WeightedDriverProposalValidator(List<WeightedDriverProposalRule> rules) {
    public List<String> validate(WeightedDriverProposal item) {
        List<String> problems = new ArrayList<>();
        for (WeightedDriverProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedDriverProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedDriverProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedDriverProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
