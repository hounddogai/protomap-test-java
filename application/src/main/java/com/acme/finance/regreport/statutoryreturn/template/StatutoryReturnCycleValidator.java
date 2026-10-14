package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return cycle. */
public record StatutoryReturnCycleValidator(List<StatutoryReturnCycleRule> rules) {
    public List<String> validate(StatutoryReturnCycle item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
