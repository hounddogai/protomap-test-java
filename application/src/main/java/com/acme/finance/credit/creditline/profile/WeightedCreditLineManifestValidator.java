package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted credit line manifest. */
public record WeightedCreditLineManifestValidator(List<WeightedCreditLineManifestRule> rules) {
    public List<String> validate(WeightedCreditLineManifest item) {
        List<String> problems = new ArrayList<>();
        for (WeightedCreditLineManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedCreditLineManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedCreditLineManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedCreditLineManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
