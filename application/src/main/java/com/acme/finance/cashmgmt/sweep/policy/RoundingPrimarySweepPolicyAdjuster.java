package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimarySweepPolicyAdjuster(double step) implements PrimarySweepPolicyStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimarySweepPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
