package com.acme.finance.taxops.withholding.ledger;

public record MinimumSeasonalWithholdingSnapshotAdjuster(double minimum) implements SeasonalWithholdingSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalWithholdingSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
