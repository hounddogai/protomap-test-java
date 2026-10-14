package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered accrual manifest. */
public record TieredAccrualManifestValidator(List<TieredAccrualManifestRule> rules) {
    public List<String> validate(TieredAccrualManifest item) {
        List<String> problems = new ArrayList<>();
        for (TieredAccrualManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredAccrualManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredAccrualManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredAccrualManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
