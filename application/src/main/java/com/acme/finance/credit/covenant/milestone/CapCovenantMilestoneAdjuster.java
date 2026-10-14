package com.acme.finance.credit.covenant.milestone;

public record CapCovenantMilestoneAdjuster(double cap) implements CovenantMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantMilestone item, double value) {
        return Math.min(value, cap);
    }
}
