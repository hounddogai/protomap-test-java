package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return group. */
public record StatutoryReturnGroupValidator(List<StatutoryReturnGroupRule> rules) {
    public List<String> validate(StatutoryReturnGroup item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
