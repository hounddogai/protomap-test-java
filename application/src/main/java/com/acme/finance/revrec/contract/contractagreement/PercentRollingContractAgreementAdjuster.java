package com.acme.finance.revrec.contract.contractagreement;

public record PercentRollingContractAgreementAdjuster(double percent) implements RollingContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingContractAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
