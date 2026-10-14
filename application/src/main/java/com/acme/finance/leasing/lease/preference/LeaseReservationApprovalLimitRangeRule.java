package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseReservationApprovalLimitRangeRule(double min, double max) implements LeaseReservationRule {
    @Override
    public List<String> check(LeaseReservation item) {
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
