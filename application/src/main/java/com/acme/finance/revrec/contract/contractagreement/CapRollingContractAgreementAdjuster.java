package com.acme.finance.revrec.contract.contractagreement;

public record CapRollingContractAgreementAdjuster(double cap) implements RollingContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingContractAgreement item, double value) {
        return Math.min(value, cap);
    }
}
