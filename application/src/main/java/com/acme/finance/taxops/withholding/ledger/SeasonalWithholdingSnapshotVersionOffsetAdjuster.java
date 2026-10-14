package com.acme.finance.taxops.withholding.ledger;

public record SeasonalWithholdingSnapshotVersionOffsetAdjuster(
        double weight) implements SeasonalWithholdingSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(SeasonalWithholdingSnapshot item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
