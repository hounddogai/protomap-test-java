package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLeaseAgreementAdjuster(
        Registry flags,
        String flag,
        double percent) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
