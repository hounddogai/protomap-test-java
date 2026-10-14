package com.acme.finance.revrec.contract.rollup;

public record ContractRollupBookingDateOffsetAdjuster(double weight) implements ContractRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ContractRollup item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
