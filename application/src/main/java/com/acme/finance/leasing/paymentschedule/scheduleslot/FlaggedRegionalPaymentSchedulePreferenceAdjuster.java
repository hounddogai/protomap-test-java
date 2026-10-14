package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalPaymentSchedulePreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalPaymentSchedulePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalPaymentSchedulePreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
