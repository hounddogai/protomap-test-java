package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral reservation. */
public record CollateralReservationValidator(List<CollateralReservationRule> rules) {
    public List<String> validate(CollateralReservation item) {
        List<String> problems = new ArrayList<>();
        for (CollateralReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
