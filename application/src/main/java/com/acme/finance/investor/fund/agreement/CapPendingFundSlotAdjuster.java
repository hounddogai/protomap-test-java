package com.acme.finance.investor.fund.agreement;

public record CapPendingFundSlotAdjuster(double cap) implements PendingFundSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingFundSlot item, double value) {
        return Math.min(value, cap);
    }
}
