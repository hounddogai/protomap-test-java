package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientDriverDigestAdjuster(double step) implements LenientDriverDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientDriverDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
