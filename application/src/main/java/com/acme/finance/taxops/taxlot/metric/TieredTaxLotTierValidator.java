package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered tax lot tier. */
public record TieredTaxLotTierValidator(List<TieredTaxLotTierRule> rules) {
    public List<String> validate(TieredTaxLotTier item) {
        List<String> problems = new ArrayList<>();
        for (TieredTaxLotTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredTaxLotTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredTaxLotTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredTaxLotTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
