package com.acme.finance.revrec.contract.agreement;

public record MinimumContractAgreementAdjuster(double minimum) implements ContractAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ContractAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
