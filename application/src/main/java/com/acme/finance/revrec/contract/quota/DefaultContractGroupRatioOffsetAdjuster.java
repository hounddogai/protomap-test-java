package com.acme.finance.revrec.contract.quota;

public record DefaultContractGroupRatioOffsetAdjuster(double weight) implements DefaultContractGroupModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(DefaultContractGroup item, double value) {
        return value + item.getRatio() * weight;
    }
}
