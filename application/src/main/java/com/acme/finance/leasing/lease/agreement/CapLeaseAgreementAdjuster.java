package com.acme.finance.leasing.lease.agreement;

public record CapLeaseAgreementAdjuster(double cap) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        return Math.min(value, cap);
    }
}
