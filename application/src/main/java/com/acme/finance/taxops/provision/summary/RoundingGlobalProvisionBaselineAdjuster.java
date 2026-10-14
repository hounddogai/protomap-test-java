package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalProvisionBaselineAdjuster(double step) implements GlobalProvisionBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalProvisionBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
