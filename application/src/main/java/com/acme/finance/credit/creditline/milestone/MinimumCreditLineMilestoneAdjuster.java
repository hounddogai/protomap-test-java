package com.acme.finance.credit.creditline.milestone;

public record MinimumCreditLineMilestoneAdjuster(double minimum) implements CreditLineMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
