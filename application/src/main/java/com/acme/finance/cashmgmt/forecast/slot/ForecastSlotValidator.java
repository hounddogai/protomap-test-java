package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast slot. */
public record ForecastSlotValidator(List<ForecastSlotRule> rules) {
    public List<String> validate(ForecastSlot item) {
        List<String> problems = new ArrayList<>();
        for (ForecastSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
