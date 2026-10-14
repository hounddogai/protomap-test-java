package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleRecordDiscountRangeRule(
        double min,
        double max) implements ScheduledPaymentScheduleRecordRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleRecord item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
