package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineExceptionAdjuster(double step) implements CreditLineExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
