package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional filing baseline. */
public record RegionalFilingBaselineValidator(List<RegionalFilingBaselineRule> rules) {
    public List<String> validate(RegionalFilingBaseline item) {
        List<String> problems = new ArrayList<>();
        for (RegionalFilingBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalFilingBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalFilingBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalFilingBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
