package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.Map;

public record LabelAdaptiveCashPositionRequestAdjuster(
        Map<String, Double> factors) implements AdaptiveCashPositionRequestFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveCashPositionRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
