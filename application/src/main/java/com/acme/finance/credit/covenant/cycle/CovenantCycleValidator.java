package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant cycle. */
public record CovenantCycleValidator(List<CovenantCycleRule> rules) {
    public List<String> validate(CovenantCycle item) {
        List<String> problems = new ArrayList<>();
        for (CovenantCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
