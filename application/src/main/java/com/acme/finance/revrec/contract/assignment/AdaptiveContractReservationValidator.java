package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive contract reservation. */
public record AdaptiveContractReservationValidator(List<AdaptiveContractReservationRule> rules) {
    public List<String> validate(AdaptiveContractReservation item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveContractReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveContractReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveContractReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveContractReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
