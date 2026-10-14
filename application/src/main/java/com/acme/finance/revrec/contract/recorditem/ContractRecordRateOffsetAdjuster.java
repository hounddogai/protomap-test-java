package com.acme.finance.revrec.contract.recorditem;

public record ContractRecordRateOffsetAdjuster(double weight) implements ContractRecordFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ContractRecord item, double value) {
        return value + item.getRate() * weight;
    }
}
