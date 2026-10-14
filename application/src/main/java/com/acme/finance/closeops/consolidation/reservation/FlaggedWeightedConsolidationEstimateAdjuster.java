package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedConsolidationEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
