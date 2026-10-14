package com.acme.finance.closeops.elimination.eliminationledger;

public record EliminationClaimTenorDaysOffsetAdjuster(double weight) implements EliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(EliminationClaim item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
