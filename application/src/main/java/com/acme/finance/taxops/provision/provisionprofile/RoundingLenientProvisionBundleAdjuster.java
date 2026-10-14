package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientProvisionBundleAdjuster(double step) implements LenientProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientProvisionBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
