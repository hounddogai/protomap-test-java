package com.acme.finance.revrec.contract.agreement;

public record PercentBatchedContractAgreementAdjuster(double percent) implements BatchedContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedContractAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
