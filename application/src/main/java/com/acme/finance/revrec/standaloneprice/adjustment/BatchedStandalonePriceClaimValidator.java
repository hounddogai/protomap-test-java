package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched standalone price claim. */
public record BatchedStandalonePriceClaimValidator(List<BatchedStandalonePriceClaimRule> rules) {
    public List<String> validate(BatchedStandalonePriceClaim item) {
        List<String> problems = new ArrayList<>();
        for (BatchedStandalonePriceClaimRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(BatchedStandalonePriceClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedStandalonePriceClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedStandalonePriceClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
