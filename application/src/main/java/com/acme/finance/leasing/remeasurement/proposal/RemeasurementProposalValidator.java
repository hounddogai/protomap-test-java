package com.acme.finance.leasing.remeasurement.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement proposal. */
public record RemeasurementProposalValidator(List<RemeasurementProposalRule> rules) {
    public List<String> validate(RemeasurementProposal item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
