package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict provision summary. */
public record StrictProvisionSummaryValidator(List<StrictProvisionSummaryRule> rules) {
    public List<String> validate(StrictProvisionSummary item) {
        List<String> problems = new ArrayList<>();
        for (StrictProvisionSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictProvisionSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictProvisionSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictProvisionSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
