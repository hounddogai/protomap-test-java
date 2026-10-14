package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled consolidation reservation. */
public record ScheduledConsolidationReservationValidator(List<ScheduledConsolidationReservationRule> rules) {
    public List<String> validate(ScheduledConsolidationReservation item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledConsolidationReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledConsolidationReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledConsolidationReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledConsolidationReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
