package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseNoticeMarginRangeRule(double min, double max) implements GlobalPeriodCloseNoticeRule {
    @Override
    public List<String> check(GlobalPeriodCloseNotice item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
