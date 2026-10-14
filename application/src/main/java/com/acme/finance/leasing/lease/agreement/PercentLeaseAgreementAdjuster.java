package com.acme.finance.leasing.lease.agreement;

public record PercentLeaseAgreementAdjuster(double percent) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
