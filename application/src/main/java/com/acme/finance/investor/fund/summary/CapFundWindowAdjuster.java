package com.acme.finance.investor.fund.summary;

public record CapFundWindowAdjuster(double cap) implements FundWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundWindow item, double value) {
        return Math.min(value, cap);
    }
}
