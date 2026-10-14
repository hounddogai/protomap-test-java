package com.acme.finance.fpna.planversion.proposal;

import java.util.Map;

public record ChannelManualPlanVersionForecastAdjuster(
        Map<String, Double> factors) implements ManualPlanVersionForecastFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ManualPlanVersionForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
