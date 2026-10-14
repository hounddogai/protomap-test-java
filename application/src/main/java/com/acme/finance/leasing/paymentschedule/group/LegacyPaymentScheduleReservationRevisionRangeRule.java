package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record LegacyPaymentScheduleReservationRevisionRangeRule(
        int min,
        int max) implements LegacyPaymentScheduleReservationRule {
    @Override
    public List<String> check(LegacyPaymentScheduleReservation item) {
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
