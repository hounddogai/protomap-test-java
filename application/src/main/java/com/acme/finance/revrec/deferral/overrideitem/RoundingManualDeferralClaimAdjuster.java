package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualDeferralClaimAdjuster(double step) implements ManualDeferralClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualDeferralClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
