package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record FallbackCashPositionQuotaMarginRangeRule(
        double min,
        double max) implements FallbackCashPositionQuotaRule {
    @Override
    public List<String> check(FallbackCashPositionQuota item) {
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
