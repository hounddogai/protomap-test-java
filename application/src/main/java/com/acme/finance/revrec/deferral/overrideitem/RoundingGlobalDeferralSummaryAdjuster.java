package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalDeferralSummaryAdjuster(double step) implements GlobalDeferralSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalDeferralSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
