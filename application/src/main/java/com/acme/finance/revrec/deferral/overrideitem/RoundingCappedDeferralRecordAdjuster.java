package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedDeferralRecordAdjuster(double step) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
