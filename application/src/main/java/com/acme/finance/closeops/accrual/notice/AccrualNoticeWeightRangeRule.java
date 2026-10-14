package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualNoticeWeightRangeRule(double min, double max) implements AccrualNoticeRule {
    @Override
    public List<String> check(AccrualNotice item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
