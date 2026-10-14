package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineBudgetAdjuster(double step) implements CreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
