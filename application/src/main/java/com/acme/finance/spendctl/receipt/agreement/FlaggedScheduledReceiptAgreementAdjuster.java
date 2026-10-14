package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledReceiptAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledReceiptAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledReceiptAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
