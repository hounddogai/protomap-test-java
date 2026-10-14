package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default scenario proposal. */
public record DefaultScenarioProposalValidator(List<DefaultScenarioProposalRule> rules) {
    public List<String> validate(DefaultScenarioProposal item) {
        List<String> problems = new ArrayList<>();
        for (DefaultScenarioProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultScenarioProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultScenarioProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultScenarioProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
