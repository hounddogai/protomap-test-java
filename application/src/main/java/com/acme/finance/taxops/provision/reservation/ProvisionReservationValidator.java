package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision reservation. */
public record ProvisionReservationValidator(List<ProvisionReservationRule> rules) {
    public List<String> validate(ProvisionReservation item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
