package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingNoticeAdjuster(double step) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
