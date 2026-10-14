package com.acme.finance.revrec.standaloneprice.window;

import java.util.Map;

public record SegmentStandalonePriceAssignmentAdjuster(
        Map<String, Double> factors) implements StandalonePriceAssignmentFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(StandalonePriceAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
