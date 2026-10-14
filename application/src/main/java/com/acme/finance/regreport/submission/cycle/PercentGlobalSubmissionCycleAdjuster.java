package com.acme.finance.regreport.submission.cycle;

public record PercentGlobalSubmissionCycleAdjuster(double percent) implements GlobalSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalSubmissionCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
