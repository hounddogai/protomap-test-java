package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral reservation. */
public record DeferralReservationValidator(List<DeferralReservationRule> rules) {
    public List<String> validate(DeferralReservation item) {
        List<String> problems = new ArrayList<>();
        for (DeferralReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
