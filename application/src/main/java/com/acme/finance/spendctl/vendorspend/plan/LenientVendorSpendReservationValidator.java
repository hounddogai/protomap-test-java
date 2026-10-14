package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient vendor spend reservation. */
public record LenientVendorSpendReservationValidator(List<LenientVendorSpendReservationRule> rules) {
    public List<String> validate(LenientVendorSpendReservation item) {
        List<String> problems = new ArrayList<>();
        for (LenientVendorSpendReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientVendorSpendReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientVendorSpendReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientVendorSpendReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
