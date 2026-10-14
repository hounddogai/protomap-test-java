package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalAmortizationEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
