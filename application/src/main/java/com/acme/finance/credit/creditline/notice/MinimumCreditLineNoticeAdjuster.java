package com.acme.finance.credit.creditline.notice;

public record MinimumCreditLineNoticeAdjuster(double minimum) implements CreditLineNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
