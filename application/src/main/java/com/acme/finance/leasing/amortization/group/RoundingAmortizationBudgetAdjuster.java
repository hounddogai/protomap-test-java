package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationBudgetAdjuster(double step) implements AmortizationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
