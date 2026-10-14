package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
