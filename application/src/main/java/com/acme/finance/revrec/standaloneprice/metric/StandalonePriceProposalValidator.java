package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price proposal. */
public record StandalonePriceProposalValidator(List<StandalonePriceProposalRule> rules) {
    public List<String> validate(StandalonePriceProposal item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
