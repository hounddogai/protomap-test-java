package com.acme.finance.revrec.standaloneprice.ledger;

public record StandalonePriceLedgerCapacityOffsetAdjuster(double weight) implements StandalonePriceLedgerStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(StandalonePriceLedger item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
