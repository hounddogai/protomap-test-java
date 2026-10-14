package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered policy breach reservation. */
public record TieredPolicyBreachReservationValidator(List<TieredPolicyBreachReservationRule> rules) {
    public List<String> validate(TieredPolicyBreachReservation item) {
        List<String> problems = new ArrayList<>();
        for (TieredPolicyBreachReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPolicyBreachReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPolicyBreachReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPolicyBreachReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
