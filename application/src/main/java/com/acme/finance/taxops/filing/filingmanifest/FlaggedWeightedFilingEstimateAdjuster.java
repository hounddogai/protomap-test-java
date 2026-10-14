package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedFilingEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedFilingEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
