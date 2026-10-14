package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAccrualAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements AccrualAgreementStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AccrualAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
