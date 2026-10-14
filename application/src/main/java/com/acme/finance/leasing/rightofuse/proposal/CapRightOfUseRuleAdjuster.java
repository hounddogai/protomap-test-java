package com.acme.finance.leasing.rightofuse.proposal;

public record CapRightOfUseRuleAdjuster(double cap) implements RightOfUseRuleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseRule item, double value) {
        return Math.min(value, cap);
    }
}
