package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive exposure allocation. */
public record AdaptiveExposureAllocationValidator(List<AdaptiveExposureAllocationRule> rules) {
    public List<String> validate(AdaptiveExposureAllocation item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveExposureAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveExposureAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveExposureAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveExposureAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
