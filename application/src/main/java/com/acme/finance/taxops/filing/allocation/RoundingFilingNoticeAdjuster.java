package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingNoticeAdjuster(double step) implements FilingNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
