package com.acme.finance.leasing.rightofuse.request;

public record PercentLegacyRightOfUseDraftAdjuster(double percent) implements LegacyRightOfUseDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyRightOfUseDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
