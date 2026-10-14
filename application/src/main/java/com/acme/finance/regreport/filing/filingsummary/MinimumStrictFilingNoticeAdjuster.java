package com.acme.finance.regreport.filing.filingsummary;

public record MinimumStrictFilingNoticeAdjuster(double minimum) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
