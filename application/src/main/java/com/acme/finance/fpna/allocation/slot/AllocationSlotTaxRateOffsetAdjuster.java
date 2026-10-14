package com.acme.finance.fpna.allocation.slot;

public record AllocationSlotTaxRateOffsetAdjuster(double weight) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
