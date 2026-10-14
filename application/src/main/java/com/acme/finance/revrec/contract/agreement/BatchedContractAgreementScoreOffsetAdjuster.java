package com.acme.finance.revrec.contract.agreement;

public record BatchedContractAgreementScoreOffsetAdjuster(double weight) implements BatchedContractAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BatchedContractAgreement item, double value) {
        return value + item.getScore() * weight;
    }
}
