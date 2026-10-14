package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyStatutoryReturnReservationEngines {
    private LegacyStatutoryReturnReservationEngines() {}

    public static LegacyStatutoryReturnReservationEngine defaultLegacyStatutoryReturnReservationEngine() {
        return new LegacyStatutoryReturnReservationEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyStatutoryReturnReservationAdjuster(-4.1),
                        new CountryLegacyStatutoryReturnReservationAdjuster(
                                new HashMap<>(Map.of("east", 0.93, "south", 0.83, "online", 1.27))),
                        new RoundingLegacyStatutoryReturnReservationAdjuster(0.5))),
                new ArrayList<>(),
                3.8,
                7624.8);
    }
}
