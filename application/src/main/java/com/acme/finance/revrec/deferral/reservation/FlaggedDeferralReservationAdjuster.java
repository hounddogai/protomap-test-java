package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDeferralReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements DeferralReservationStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DeferralReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
