package com.acme.finance.cashmgmt.cashposition.positiondraft;

public record CapCashPositionMappingAdjuster(double cap) implements CashPositionMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionMapping item, double value) {
        return Math.min(value, cap);
    }
}
