package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalRenewalPolicyAdjuster(double step) implements GlobalRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalRenewalPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
