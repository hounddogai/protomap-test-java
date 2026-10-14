package com.acme.finance.investor.commitment.cycle;

import java.util.Map;

public record SegmentLenientCommitmentCycleAdjuster(
        Map<String, Double> factors) implements LenientCommitmentCycleModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LenientCommitmentCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
