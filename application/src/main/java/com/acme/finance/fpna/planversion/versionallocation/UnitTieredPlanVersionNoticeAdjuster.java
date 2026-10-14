package com.acme.finance.fpna.planversion.versionallocation;

import java.util.Map;

public record UnitTieredPlanVersionNoticeAdjuster(
        Map<String, Double> factors) implements TieredPlanVersionNoticeModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(TieredPlanVersionNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
