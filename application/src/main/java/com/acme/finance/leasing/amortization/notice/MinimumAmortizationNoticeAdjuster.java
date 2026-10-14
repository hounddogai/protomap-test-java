package com.acme.finance.leasing.amortization.notice;

public record MinimumAmortizationNoticeAdjuster(double minimum) implements AmortizationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
