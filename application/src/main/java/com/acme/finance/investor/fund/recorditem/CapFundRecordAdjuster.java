package com.acme.finance.investor.fund.recorditem;

public record CapFundRecordAdjuster(double cap) implements FundRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundRecord item, double value) {
        return Math.min(value, cap);
    }
}
