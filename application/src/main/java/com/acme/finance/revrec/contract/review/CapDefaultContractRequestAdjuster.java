package com.acme.finance.revrec.contract.review;

public record CapDefaultContractRequestAdjuster(double cap) implements DefaultContractRequestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultContractRequest item, double value) {
        return Math.min(value, cap);
    }
}
