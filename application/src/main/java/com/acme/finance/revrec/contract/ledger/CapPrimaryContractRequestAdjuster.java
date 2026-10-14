package com.acme.finance.revrec.contract.ledger;

public record CapPrimaryContractRequestAdjuster(double cap) implements PrimaryContractRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryContractRequest item, double value) {
        return Math.min(value, cap);
    }
}
