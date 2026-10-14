package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict standalone price variance. */
public record StrictStandalonePriceVarianceValidator(List<StrictStandalonePriceVarianceRule> rules) {
    public List<String> validate(StrictStandalonePriceVariance item) {
        List<String> problems = new ArrayList<>();
        for (StrictStandalonePriceVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictStandalonePriceVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictStandalonePriceVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictStandalonePriceVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
