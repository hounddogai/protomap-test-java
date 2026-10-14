package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing preference. */
public record FilingPreferenceValidator(List<FilingPreferenceRule> rules) {
    public List<String> validate(FilingPreference item) {
        List<String> problems = new ArrayList<>();
        for (FilingPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
