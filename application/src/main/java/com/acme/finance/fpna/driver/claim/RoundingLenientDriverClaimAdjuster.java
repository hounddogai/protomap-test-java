package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientDriverClaimAdjuster(double step) implements LenientDriverClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientDriverClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
