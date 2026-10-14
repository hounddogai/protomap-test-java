package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped standalone price claim. */
public record CappedStandalonePriceClaimValidator(List<CappedStandalonePriceClaimRule> rules) {
    public List<String> validate(CappedStandalonePriceClaim item) {
        List<String> problems = new ArrayList<>();
        for (CappedStandalonePriceClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedStandalonePriceClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedStandalonePriceClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedStandalonePriceClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
