package com.acme.finance.leasing.amortization.amortizationrule;

public record CapRegionalAmortizationRuleAdjuster(double cap) implements RegionalAmortizationRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAmortizationRule item, double value) {
        return Math.min(value, cap);
    }
}
