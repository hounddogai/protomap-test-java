package com.acme.finance.revrec.standaloneprice.adjustment;

public record StandalonePriceAllocationPriorityOffsetAdjuster(double weight) implements StandalonePriceAllocationStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceAllocation item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
