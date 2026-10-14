package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureReservationEngines {
    private ExposureReservationEngines() {}

    public static ExposureReservationEngine defaultExposureReservationEngine(Registry flags) {
        return new ExposureReservationEngine(
                new ArrayList<>(List.of(
                        new FlaggedExposureReservationAdjuster(flags, "exposure-reservation-seasonal", 0.7),
                        new RoundingExposureReservationAdjuster(0.1),
                        new CapExposureReservationAdjuster(27611.0))),
                new ArrayList<>(),
                1.2,
                47099.7);
    }
}
