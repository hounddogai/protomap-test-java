package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientAmortizationClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
