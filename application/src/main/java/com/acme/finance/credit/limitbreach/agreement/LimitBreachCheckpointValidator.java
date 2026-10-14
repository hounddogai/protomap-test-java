package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach checkpoint. */
public record LimitBreachCheckpointValidator(List<LimitBreachCheckpointRule> rules) {
    public List<String> validate(LimitBreachCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
