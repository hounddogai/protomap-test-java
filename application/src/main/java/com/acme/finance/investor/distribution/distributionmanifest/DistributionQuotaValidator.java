package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution quota. */
public record DistributionQuotaValidator(List<DistributionQuotaRule> rules) {
    public List<String> validate(DistributionQuota item) {
        List<String> problems = new ArrayList<>();
        for (DistributionQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
