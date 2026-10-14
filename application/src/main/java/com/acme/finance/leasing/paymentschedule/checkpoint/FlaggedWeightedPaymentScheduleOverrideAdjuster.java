package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedPaymentScheduleOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedPaymentScheduleOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
