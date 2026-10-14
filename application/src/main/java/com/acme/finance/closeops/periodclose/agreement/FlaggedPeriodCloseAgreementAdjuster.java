package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPeriodCloseAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements PeriodCloseAgreementStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PeriodCloseAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
