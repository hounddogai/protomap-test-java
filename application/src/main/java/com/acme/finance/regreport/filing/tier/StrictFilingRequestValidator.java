package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict filing request. */
public record StrictFilingRequestValidator(List<StrictFilingRequestRule> rules) {
    public List<String> validate(StrictFilingRequest item) {
        List<String> problems = new ArrayList<>();
        for (StrictFilingRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictFilingRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictFilingRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictFilingRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
