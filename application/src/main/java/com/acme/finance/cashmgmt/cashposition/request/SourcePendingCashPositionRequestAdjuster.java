package com.acme.finance.cashmgmt.cashposition.request;

import java.util.Map;

public record SourcePendingCashPositionRequestAdjuster(
        Map<String, Double> factors) implements PendingCashPositionRequestFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PendingCashPositionRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
