package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy statutory return reservation. */
public record LegacyStatutoryReturnReservationValidator(List<LegacyStatutoryReturnReservationRule> rules) {
    public List<String> validate(LegacyStatutoryReturnReservation item) {
        List<String> problems = new ArrayList<>();
        for (LegacyStatutoryReturnReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyStatutoryReturnReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyStatutoryReturnReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyStatutoryReturnReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
