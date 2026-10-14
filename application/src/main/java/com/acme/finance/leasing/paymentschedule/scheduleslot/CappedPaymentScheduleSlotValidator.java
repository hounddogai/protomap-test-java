package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped payment schedule slot. */
public record CappedPaymentScheduleSlotValidator(List<CappedPaymentScheduleSlotRule> rules) {
    public List<String> validate(CappedPaymentScheduleSlot item) {
        List<String> problems = new ArrayList<>();
        for (CappedPaymentScheduleSlotRule rule : rules) {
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

    public void requireValid(CappedPaymentScheduleSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedPaymentScheduleSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedPaymentScheduleSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
