package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalPaymentScheduleScoreSequenceRangeRule(int min, int max) implements GlobalPaymentScheduleScoreRule {
    @Override
    public List<String> check(GlobalPaymentScheduleScore item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
