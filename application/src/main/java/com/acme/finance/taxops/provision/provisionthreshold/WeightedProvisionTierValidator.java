package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted provision tier. */
public record WeightedProvisionTierValidator(List<WeightedProvisionTierRule> rules) {
    public List<String> validate(WeightedProvisionTier item) {
        List<String> problems = new ArrayList<>();
        for (WeightedProvisionTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedProvisionTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedProvisionTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedProvisionTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
