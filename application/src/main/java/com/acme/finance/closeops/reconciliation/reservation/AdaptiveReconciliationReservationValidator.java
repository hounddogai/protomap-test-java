package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive reconciliation reservation. */
public record AdaptiveReconciliationReservationValidator(List<AdaptiveReconciliationReservationRule> rules) {
    public List<String> validate(AdaptiveReconciliationReservation item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveReconciliationReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveReconciliationReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveReconciliationReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveReconciliationReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
