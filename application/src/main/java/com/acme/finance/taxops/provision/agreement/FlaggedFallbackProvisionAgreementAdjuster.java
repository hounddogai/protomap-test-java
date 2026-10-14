package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackProvisionAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
