package com.acme.finance.cashmgmt.cashposition.exception;

public record CashPositionClaimLimitOffsetAdjuster(double weight) implements CashPositionClaimStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(CashPositionClaim item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
