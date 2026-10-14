package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price preference. */
public record StandalonePricePreferenceValidator(List<StandalonePricePreferenceRule> rules) {
    public List<String> validate(StandalonePricePreference item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePricePreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePricePreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePricePreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePricePreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
