package com.acme.finance.cashmgmt.sweep.policy;

public record MinimumAdaptiveSweepPolicyAdjuster(double minimum) implements AdaptiveSweepPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveSweepPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
