package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
