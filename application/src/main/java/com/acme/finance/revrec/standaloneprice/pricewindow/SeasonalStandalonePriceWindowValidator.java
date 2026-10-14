package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal standalone price window. */
public record SeasonalStandalonePriceWindowValidator(List<SeasonalStandalonePriceWindowRule> rules) {
    public List<String> validate(SeasonalStandalonePriceWindow item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalStandalonePriceWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalStandalonePriceWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalStandalonePriceWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalStandalonePriceWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
