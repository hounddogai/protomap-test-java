package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPaymentScheduleClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements PaymentScheduleClaimStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PaymentScheduleClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
