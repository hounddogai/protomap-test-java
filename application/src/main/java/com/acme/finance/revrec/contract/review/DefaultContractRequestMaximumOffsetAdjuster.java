package com.acme.finance.revrec.contract.review;

public record DefaultContractRequestMaximumOffsetAdjuster(double weight) implements DefaultContractRequestModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(DefaultContractRequest item, double value) {
        return value + item.getMaximum() * weight;
    }
}
