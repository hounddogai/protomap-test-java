package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveSweepPolicyAdjuster(double step) implements AdaptiveSweepPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveSweepPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
