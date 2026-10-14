package com.acme.finance.investor.fund.proposal;

public record CapGlobalFundSlotAdjuster(double cap) implements GlobalFundSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalFundSlot item, double value) {
        return Math.min(value, cap);
    }
}
