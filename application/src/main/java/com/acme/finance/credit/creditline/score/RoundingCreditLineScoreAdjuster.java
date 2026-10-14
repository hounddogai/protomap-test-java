package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineScoreAdjuster(double step) implements CreditLineScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
