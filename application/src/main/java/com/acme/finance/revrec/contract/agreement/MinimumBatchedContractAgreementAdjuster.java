package com.acme.finance.revrec.contract.agreement;

public record MinimumBatchedContractAgreementAdjuster(double minimum) implements BatchedContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedContractAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
