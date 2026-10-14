package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient provision tier. */
public record LenientProvisionTierValidator(List<LenientProvisionTierRule> rules) {
    public List<String> validate(LenientProvisionTier item) {
        List<String> problems = new ArrayList<>();
        for (LenientProvisionTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientProvisionTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientProvisionTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientProvisionTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
