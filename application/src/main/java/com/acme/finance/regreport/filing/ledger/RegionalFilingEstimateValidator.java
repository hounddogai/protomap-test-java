package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional filing estimate. */
public record RegionalFilingEstimateValidator(List<RegionalFilingEstimateRule> rules) {
    public List<String> validate(RegionalFilingEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RegionalFilingEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalFilingEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalFilingEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalFilingEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
