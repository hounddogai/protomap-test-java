package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDefaultReconciliationAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements DefaultReconciliationAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DefaultReconciliationAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
