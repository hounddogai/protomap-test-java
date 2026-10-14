package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSweepAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements SweepAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SweepAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
