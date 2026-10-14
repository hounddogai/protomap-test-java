package com.acme.finance.spendctl.policybreach.overrideitem;

public record CapPolicyBreachSlotAdjuster(double cap) implements PolicyBreachSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachSlot item, double value) {
        return Math.min(value, cap);
    }
}
