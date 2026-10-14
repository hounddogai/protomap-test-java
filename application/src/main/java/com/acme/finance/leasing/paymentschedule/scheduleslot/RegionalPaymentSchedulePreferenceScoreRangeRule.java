package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentSchedulePreferenceScoreRangeRule(
        double min,
        double max) implements RegionalPaymentSchedulePreferenceRule {
    @Override
    public List<String> check(RegionalPaymentSchedulePreference item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
