package com.acme.finance.regreport.filing.filingsummary;

public record PercentStrictFilingNoticeAdjuster(double percent) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
