package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAmortizationRuleAdjuster(double step) implements RegionalAmortizationRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAmortizationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
