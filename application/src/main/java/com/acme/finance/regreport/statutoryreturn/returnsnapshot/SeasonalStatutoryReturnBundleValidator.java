package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal statutory return bundle. */
public record SeasonalStatutoryReturnBundleValidator(List<SeasonalStatutoryReturnBundleRule> rules) {
    public List<String> validate(SeasonalStatutoryReturnBundle item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalStatutoryReturnBundleRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(SeasonalStatutoryReturnBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalStatutoryReturnBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalStatutoryReturnBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
