package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineRuleAdjuster(double step) implements CreditLineRuleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
