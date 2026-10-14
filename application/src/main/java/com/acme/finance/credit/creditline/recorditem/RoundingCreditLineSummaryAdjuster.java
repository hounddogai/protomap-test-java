package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineSummaryAdjuster(double step) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
