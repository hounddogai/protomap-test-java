package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a exposure entry. */
public record ExposureEntryValidator(List<ExposureEntryRule> rules) {
    public List<String> validate(ExposureEntry item) {
        List<String> problems = new ArrayList<>();
        for (ExposureEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ExposureEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ExposureEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ExposureEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
