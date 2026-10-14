package com.acme.finance.investor.capitalcall.template;

public record CapWeightedCapitalCallTierAdjuster(double cap) implements WeightedCapitalCallTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedCapitalCallTier item, double value) {
        return Math.min(value, cap);
    }
}
