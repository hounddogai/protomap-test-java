package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralReservationApprovalLimitRangeRule(double min, double max) implements DeferralReservationRule {
    @Override
    public List<String> check(DeferralReservation item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
