package com.acme.finance.revrec.deferral.schedule;

public record PercentGlobalDeferralBatchAdjuster(double percent) implements GlobalDeferralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalDeferralBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
