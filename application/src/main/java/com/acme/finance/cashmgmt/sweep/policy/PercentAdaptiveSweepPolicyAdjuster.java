package com.acme.finance.cashmgmt.sweep.policy;

public record PercentAdaptiveSweepPolicyAdjuster(double percent) implements AdaptiveSweepPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveSweepPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
