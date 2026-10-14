package com.acme.finance.revrec.standaloneprice.ledger;

public record PercentStandalonePriceLedgerAdjuster(double percent) implements StandalonePriceLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
