package com.acme.finance.credit.creditline.slot;

public record CapCreditLineSlotAdjuster(double cap) implements CreditLineSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineSlot item, double value) {
        return Math.min(value, cap);
    }
}
