package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card forecast. */
public record PurchaseCardForecastValidator(List<PurchaseCardForecastRule> rules) {
    public List<String> validate(PurchaseCardForecast item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
