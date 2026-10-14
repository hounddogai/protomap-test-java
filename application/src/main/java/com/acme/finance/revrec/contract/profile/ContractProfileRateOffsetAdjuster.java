package com.acme.finance.revrec.contract.profile;

public record ContractProfileRateOffsetAdjuster(double weight) implements ContractProfileModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ContractProfile item, double value) {
        return value + item.getRate() * weight;
    }
}
