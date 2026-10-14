package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped standalone price template. */
public record CappedStandalonePriceTemplateValidator(List<CappedStandalonePriceTemplateRule> rules) {
    public List<String> validate(CappedStandalonePriceTemplate item) {
        List<String> problems = new ArrayList<>();
        for (CappedStandalonePriceTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedStandalonePriceTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedStandalonePriceTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedStandalonePriceTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
