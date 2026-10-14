package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStatutoryReturnReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements StatutoryReturnReservationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StatutoryReturnReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
