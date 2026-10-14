package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSlotRatioRangeRule(double min, double max) implements PaymentScheduleSlotRule {
    @Override
    public List<String> check(PaymentScheduleSlot item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
