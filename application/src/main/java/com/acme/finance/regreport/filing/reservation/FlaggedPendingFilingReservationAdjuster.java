package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingFilingReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingFilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingFilingReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
