package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default standalone price proposal. */
public record DefaultStandalonePriceProposalValidator(List<DefaultStandalonePriceProposalRule> rules) {
    public List<String> validate(DefaultStandalonePriceProposal item) {
        List<String> problems = new ArrayList<>();
        for (DefaultStandalonePriceProposalRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultStandalonePriceProposal item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultStandalonePriceProposal> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultStandalonePriceProposal item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
