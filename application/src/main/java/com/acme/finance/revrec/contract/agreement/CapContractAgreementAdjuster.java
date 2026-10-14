package com.acme.finance.revrec.contract.agreement;

public record CapContractAgreementAdjuster(double cap) implements ContractAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractAgreement item, double value) {
        return Math.min(value, cap);
    }
}
