package com.acme.finance.taxops.filing.manifest;

public record FilingAllocationTaxRateOffsetAdjuster(double weight) implements FilingAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(FilingAllocation item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
