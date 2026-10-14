package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy receipt reservation. */
public record LegacyReceiptReservationValidator(List<LegacyReceiptReservationRule> rules) {
    public List<String> validate(LegacyReceiptReservation item) {
        List<String> problems = new ArrayList<>();
        for (LegacyReceiptReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyReceiptReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyReceiptReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyReceiptReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
