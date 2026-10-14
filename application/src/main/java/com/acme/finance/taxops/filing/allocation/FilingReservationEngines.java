package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingReservationEngines {
    private FilingReservationEngines() {}

    public static FilingReservationEngine defaultFilingReservationEngine() {
        return new FilingReservationEngine(
                new ArrayList<>(List.of(
                        new PercentFilingReservationAdjuster(8.4),
                        new LabelFilingReservationAdjuster(new HashMap<>(Map.of("east", 0.88, "retail", 1.12, "online", 0.71))),
                        new RoundingFilingReservationAdjuster(0.25),
                        new TieredFilingReservationAdjuster(
                                new ArrayList<>(List.of(2083.0, 5428.0, 8252.0)),
                                new ArrayList<>(List.of(1.06, 0.92, 0.81))),
                        new CapFilingReservationAdjuster(15882.0))),
                new ArrayList<>(),
                3.1,
                24043.2);
    }
}
