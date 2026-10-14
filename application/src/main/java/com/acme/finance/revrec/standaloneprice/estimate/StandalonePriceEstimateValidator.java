package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price estimate. */
public record StandalonePriceEstimateValidator(List<StandalonePriceEstimateRule> rules) {
    public List<String> validate(StandalonePriceEstimate item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
