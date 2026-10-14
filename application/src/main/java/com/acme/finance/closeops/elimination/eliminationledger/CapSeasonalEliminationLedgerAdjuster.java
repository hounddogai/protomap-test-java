package com.acme.finance.closeops.elimination.eliminationledger;

public record CapSeasonalEliminationLedgerAdjuster(double cap) implements SeasonalEliminationLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalEliminationLedger item, double value) {
        return Math.min(value, cap);
    }
}
