package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingNoticeFloorValueRangeRule(double min, double max) implements RegionalBillingNoticeRule {
    @Override
    public List<String> check(RegionalBillingNotice item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
