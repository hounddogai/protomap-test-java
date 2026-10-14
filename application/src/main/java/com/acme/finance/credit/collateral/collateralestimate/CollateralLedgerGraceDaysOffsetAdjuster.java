package com.acme.finance.credit.collateral.collateralestimate;

public record CollateralLedgerGraceDaysOffsetAdjuster(double weight) implements CollateralLedgerStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(CollateralLedger item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
