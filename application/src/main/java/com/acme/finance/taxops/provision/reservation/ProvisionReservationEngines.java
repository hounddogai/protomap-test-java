package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionReservationEngines {
    private ProvisionReservationEngines() {}

    public static ProvisionReservationEngine defaultProvisionReservationEngine(Registry flags) {
        return new ProvisionReservationEngine(
                new ArrayList<>(List.of(
                        new PercentProvisionReservationAdjuster(-23.0),
                        new MinimumProvisionReservationAdjuster(12.3),
                        new FlaggedProvisionReservationAdjuster(flags, "provision-reservation-global", -1.0),
                        new TieredProvisionReservationAdjuster(
                                new ArrayList<>(List.of(1341.0, 1990.0, 5756.0, 6460.0)),
                                new ArrayList<>(List.of(1.1, 0.92, 0.9, 1.06))),
                        new RoundingProvisionReservationAdjuster(0.1))),
                new ArrayList<>(),
                0.3,
                46223.6);
    }
}
