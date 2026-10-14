package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleItemCapacityRangeRule(int min, int max) implements PrimaryPaymentScheduleItemRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleItem item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
