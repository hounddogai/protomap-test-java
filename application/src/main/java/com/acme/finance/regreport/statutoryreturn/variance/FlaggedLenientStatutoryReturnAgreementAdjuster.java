package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientStatutoryReturnAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientStatutoryReturnAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientStatutoryReturnAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
