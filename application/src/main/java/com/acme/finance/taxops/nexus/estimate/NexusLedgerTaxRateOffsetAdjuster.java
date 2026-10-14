package com.acme.finance.taxops.nexus.estimate;

public record NexusLedgerTaxRateOffsetAdjuster(double weight) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
