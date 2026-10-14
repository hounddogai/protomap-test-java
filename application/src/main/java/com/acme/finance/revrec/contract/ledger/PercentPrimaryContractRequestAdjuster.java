package com.acme.finance.revrec.contract.ledger;

public record PercentPrimaryContractRequestAdjuster(double percent) implements PrimaryContractRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryContractRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
