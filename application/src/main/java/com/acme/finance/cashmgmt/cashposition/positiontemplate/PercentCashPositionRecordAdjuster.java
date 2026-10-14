package com.acme.finance.cashmgmt.cashposition.positiontemplate;

public record PercentCashPositionRecordAdjuster(double percent) implements CashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
