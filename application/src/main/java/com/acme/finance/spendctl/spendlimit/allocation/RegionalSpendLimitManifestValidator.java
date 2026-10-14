package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional spend limit manifest. */
public record RegionalSpendLimitManifestValidator(List<RegionalSpendLimitManifestRule> rules) {
    public List<String> validate(RegionalSpendLimitManifest item) {
        List<String> problems = new ArrayList<>();
        for (RegionalSpendLimitManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalSpendLimitManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalSpendLimitManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalSpendLimitManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
