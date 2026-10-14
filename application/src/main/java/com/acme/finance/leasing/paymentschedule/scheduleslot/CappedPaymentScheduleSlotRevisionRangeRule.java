package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record CappedPaymentScheduleSlotRevisionRangeRule(int min, int max) implements CappedPaymentScheduleSlotRule {
    @Override
    public List<String> check(CappedPaymentScheduleSlot item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
