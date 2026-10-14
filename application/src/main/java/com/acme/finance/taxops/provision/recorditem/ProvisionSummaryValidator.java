package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision summary. */
public record ProvisionSummaryValidator(List<ProvisionSummaryRule> rules) {
    public List<String> validate(ProvisionSummary item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
