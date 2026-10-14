package com.acme.finance.revrec.contract.contractbundle;

public record BatchedContractProfileMaximumOffsetAdjuster(double weight) implements BatchedContractProfileModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(BatchedContractProfile item, double value) {
        return value + item.getMaximum() * weight;
    }
}
