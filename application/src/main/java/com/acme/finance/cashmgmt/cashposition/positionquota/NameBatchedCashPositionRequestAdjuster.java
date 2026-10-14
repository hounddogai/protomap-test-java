package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.Map;

public record NameBatchedCashPositionRequestAdjuster(
        Map<String, Double> factors) implements BatchedCashPositionRequestModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedCashPositionRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
