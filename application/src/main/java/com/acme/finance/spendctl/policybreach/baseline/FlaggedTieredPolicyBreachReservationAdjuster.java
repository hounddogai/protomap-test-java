package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredPolicyBreachReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredPolicyBreachReservationStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredPolicyBreachReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
