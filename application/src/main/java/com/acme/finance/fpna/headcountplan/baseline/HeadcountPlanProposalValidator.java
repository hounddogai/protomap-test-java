package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan proposal. */
public record HeadcountPlanProposalValidator(List<HeadcountPlanProposalRule> rules) {
    public List<String> validate(HeadcountPlanProposal item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
