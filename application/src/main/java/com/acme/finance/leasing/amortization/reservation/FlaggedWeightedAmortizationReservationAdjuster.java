package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedAmortizationReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
