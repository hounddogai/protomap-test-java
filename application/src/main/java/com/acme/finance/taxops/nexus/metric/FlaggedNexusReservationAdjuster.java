package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNexusReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements NexusReservationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NexusReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
