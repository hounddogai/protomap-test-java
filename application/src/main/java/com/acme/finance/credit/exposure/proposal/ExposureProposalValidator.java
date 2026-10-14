package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a exposure proposal. */
public record ExposureProposalValidator(List<ExposureProposalRule> rules) {
    public List<String> validate(ExposureProposal item) {
        List<String> problems = new ArrayList<>();
        for (ExposureProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ExposureProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ExposureProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ExposureProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
