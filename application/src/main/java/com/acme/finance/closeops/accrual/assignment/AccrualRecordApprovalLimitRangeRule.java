package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record AccrualRecordApprovalLimitRangeRule(double min, double max) implements AccrualRecordRule {
    @Override
    public List<String> check(AccrualRecord item) {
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
