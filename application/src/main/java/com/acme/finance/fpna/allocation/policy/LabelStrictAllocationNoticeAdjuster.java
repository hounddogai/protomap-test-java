package com.acme.finance.fpna.allocation.policy;

import java.util.Map;

public record LabelStrictAllocationNoticeAdjuster(
        Map<String, Double> factors) implements StrictAllocationNoticeModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictAllocationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
