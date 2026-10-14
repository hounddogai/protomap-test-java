package com.acme.finance.fpna.driver.claim;

public record MinimumLenientDriverClaimAdjuster(double minimum) implements LenientDriverClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientDriverClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
