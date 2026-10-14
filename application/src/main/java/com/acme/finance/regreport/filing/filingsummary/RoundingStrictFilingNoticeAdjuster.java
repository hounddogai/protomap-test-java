package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictFilingNoticeAdjuster(double step) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
