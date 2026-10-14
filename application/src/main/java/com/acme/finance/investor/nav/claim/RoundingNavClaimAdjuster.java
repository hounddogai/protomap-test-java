package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavClaimAdjuster(double step) implements NavClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
