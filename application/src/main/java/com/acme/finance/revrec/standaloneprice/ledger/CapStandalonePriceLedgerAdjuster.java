package com.acme.finance.revrec.standaloneprice.ledger;

public record CapStandalonePriceLedgerAdjuster(double cap) implements StandalonePriceLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceLedger item, double value) {
        return Math.min(value, cap);
    }
}
