package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional statutory return target. */
public record RegionalStatutoryReturnTargetValidator(List<RegionalStatutoryReturnTargetRule> rules) {
    public List<String> validate(RegionalStatutoryReturnTarget item) {
        List<String> problems = new ArrayList<>();
        for (RegionalStatutoryReturnTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalStatutoryReturnTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalStatutoryReturnTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalStatutoryReturnTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
