package com.acme.finance.regreport.statutoryreturn.claim;

public record CapStatutoryReturnMilestoneAdjuster(double cap) implements StatutoryReturnMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnMilestone item, double value) {
        return Math.min(value, cap);
    }
}
