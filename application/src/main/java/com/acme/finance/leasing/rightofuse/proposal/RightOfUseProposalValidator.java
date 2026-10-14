package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use proposal. */
public record RightOfUseProposalValidator(List<RightOfUseProposalRule> rules) {
    public List<String> validate(RightOfUseProposal item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
