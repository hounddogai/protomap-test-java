package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackProvisionRecordAdjuster(double step) implements FallbackProvisionRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackProvisionRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
