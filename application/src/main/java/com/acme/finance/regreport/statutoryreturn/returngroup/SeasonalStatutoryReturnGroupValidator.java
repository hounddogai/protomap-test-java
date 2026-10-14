package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal statutory return group. */
public record SeasonalStatutoryReturnGroupValidator(List<SeasonalStatutoryReturnGroupRule> rules) {
    public List<String> validate(SeasonalStatutoryReturnGroup item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalStatutoryReturnGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalStatutoryReturnGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalStatutoryReturnGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalStatutoryReturnGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
