package com.acme.finance.leasing.renewal.claim;

public record MinimumRenewalMilestoneAdjuster(double minimum) implements RenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
