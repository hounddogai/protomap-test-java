package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal filing estimate. */
public record SeasonalFilingEstimateValidator(List<SeasonalFilingEstimateRule> rules) {
    public List<String> validate(SeasonalFilingEstimate item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalFilingEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalFilingEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalFilingEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalFilingEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
