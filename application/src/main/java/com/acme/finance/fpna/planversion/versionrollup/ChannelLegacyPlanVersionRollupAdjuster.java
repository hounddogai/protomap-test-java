package com.acme.finance.fpna.planversion.versionrollup;

import java.util.Map;

public record ChannelLegacyPlanVersionRollupAdjuster(
        Map<String, Double> factors) implements LegacyPlanVersionRollupModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LegacyPlanVersionRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
