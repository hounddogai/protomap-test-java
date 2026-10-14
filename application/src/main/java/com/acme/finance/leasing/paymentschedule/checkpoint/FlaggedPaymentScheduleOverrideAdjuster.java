package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPaymentScheduleOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements PaymentScheduleOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PaymentScheduleOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
