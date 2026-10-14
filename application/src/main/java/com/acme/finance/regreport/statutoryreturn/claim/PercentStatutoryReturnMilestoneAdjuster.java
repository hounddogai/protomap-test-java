package com.acme.finance.regreport.statutoryreturn.claim;

public record PercentStatutoryReturnMilestoneAdjuster(double percent) implements StatutoryReturnMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
