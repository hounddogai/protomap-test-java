package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary statutory return variance. */
public record PrimaryStatutoryReturnVarianceValidator(List<PrimaryStatutoryReturnVarianceRule> rules) {
    public List<String> validate(PrimaryStatutoryReturnVariance item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryStatutoryReturnVarianceRule rule : rules) {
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

    public void requireValid(PrimaryStatutoryReturnVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryStatutoryReturnVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryStatutoryReturnVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
