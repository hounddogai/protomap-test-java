package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineRecordAdjuster(double step) implements CreditLineRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
