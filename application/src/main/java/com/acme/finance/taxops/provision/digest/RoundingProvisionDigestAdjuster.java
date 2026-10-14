package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionDigestAdjuster(double step) implements ProvisionDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
