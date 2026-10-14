package com.acme.finance.fpna.variance.notice;

public record PercentPrimaryVarianceNoticeAdjuster(double percent) implements PrimaryVarianceNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryVarianceNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
