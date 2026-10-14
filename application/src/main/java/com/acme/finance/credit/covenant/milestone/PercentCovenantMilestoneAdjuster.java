package com.acme.finance.credit.covenant.milestone;

public record PercentCovenantMilestoneAdjuster(double percent) implements CovenantMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
