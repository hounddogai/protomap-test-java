package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending scenario reservation. */
public record PendingScenarioReservationValidator(List<PendingScenarioReservationRule> rules) {
    public List<String> validate(PendingScenarioReservation item) {
        List<String> problems = new ArrayList<>();
        for (PendingScenarioReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingScenarioReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingScenarioReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingScenarioReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
