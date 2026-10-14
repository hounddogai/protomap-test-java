package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled tax return proposal. */
public record ScheduledTaxReturnProposalValidator(List<ScheduledTaxReturnProposalRule> rules) {
    public List<String> validate(ScheduledTaxReturnProposal item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTaxReturnProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledTaxReturnProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTaxReturnProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTaxReturnProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
