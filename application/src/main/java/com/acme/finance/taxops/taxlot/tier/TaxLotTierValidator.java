package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot tier. */
public record TaxLotTierValidator(List<TaxLotTierRule> rules) {
    public List<String> validate(TaxLotTier item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
