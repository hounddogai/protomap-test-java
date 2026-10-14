package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.Map;

public record ChannelCashPositionExceptionAdjuster(Map<String, Double> factors) implements CashPositionExceptionStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(CashPositionException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
