package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalEliminationLedgerAdjuster(double step) implements SeasonalEliminationLedgerFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalEliminationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
