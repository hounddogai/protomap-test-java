package com.acme.finance.fpna.variance.draft;

public record PercentVarianceNoticeAdjuster(double percent) implements VarianceNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
