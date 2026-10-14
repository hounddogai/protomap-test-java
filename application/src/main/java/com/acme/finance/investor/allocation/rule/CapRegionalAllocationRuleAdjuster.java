package com.acme.finance.investor.allocation.rule;

public record CapRegionalAllocationRuleAdjuster(double cap) implements RegionalAllocationRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAllocationRule item, double value) {
        return Math.min(value, cap);
    }
}
