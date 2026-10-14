package com.acme.finance.investor.fund.estimate;

public record CapFundDraftAdjuster(double cap) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        return Math.min(value, cap);
    }
}
