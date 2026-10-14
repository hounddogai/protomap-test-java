package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled exposure proposal. */
public record ScheduledExposureProposalValidator(List<ScheduledExposureProposalRule> rules) {
    public List<String> validate(ScheduledExposureProposal item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledExposureProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledExposureProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledExposureProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledExposureProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
