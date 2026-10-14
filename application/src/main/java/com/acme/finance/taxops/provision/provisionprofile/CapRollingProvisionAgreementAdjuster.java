package com.acme.finance.taxops.provision.provisionprofile;

public record CapRollingProvisionAgreementAdjuster(double cap) implements RollingProvisionAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingProvisionAgreement item, double value) {
        return Math.min(value, cap);
    }
}
