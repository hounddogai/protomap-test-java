package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackCreditLineAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackCreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackCreditLineAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
