package com.acme.finance.leasing.amortization.policy;

import java.util.Map;

public record ChannelGlobalAmortizationEstimateAdjuster(
        Map<String, Double> factors) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
