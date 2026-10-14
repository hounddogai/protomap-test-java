package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalPaymentScheduleScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalPaymentScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalPaymentScheduleScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
