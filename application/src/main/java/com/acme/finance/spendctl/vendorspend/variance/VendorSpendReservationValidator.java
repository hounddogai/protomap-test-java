package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend reservation. */
public record VendorSpendReservationValidator(List<VendorSpendReservationRule> rules) {
    public List<String> validate(VendorSpendReservation item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendReservationRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
