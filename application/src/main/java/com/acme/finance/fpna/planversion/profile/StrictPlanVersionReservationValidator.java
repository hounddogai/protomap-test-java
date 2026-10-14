package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict plan version reservation. */
public record StrictPlanVersionReservationValidator(List<StrictPlanVersionReservationRule> rules) {
    public List<String> validate(StrictPlanVersionReservation item) {
        List<String> problems = new ArrayList<>();
        for (StrictPlanVersionReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPlanVersionReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPlanVersionReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPlanVersionReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
