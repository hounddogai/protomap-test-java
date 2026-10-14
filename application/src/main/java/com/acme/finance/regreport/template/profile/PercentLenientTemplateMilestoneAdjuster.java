package com.acme.finance.regreport.template.profile;

public record PercentLenientTemplateMilestoneAdjuster(double percent) implements LenientTemplateMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientTemplateMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
