package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing bundle. */
public record FilingBundleValidator(List<FilingBundleRule> rules) {
    public List<String> validate(FilingBundle item) {
        List<String> problems = new ArrayList<>();
        for (FilingBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
