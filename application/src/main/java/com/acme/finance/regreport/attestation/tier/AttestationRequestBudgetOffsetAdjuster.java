package com.acme.finance.regreport.attestation.tier;

public record AttestationRequestBudgetOffsetAdjuster(double weight) implements AttestationRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(AttestationRequest item, double value) {
        return value + item.getBudget() * weight;
    }
}
