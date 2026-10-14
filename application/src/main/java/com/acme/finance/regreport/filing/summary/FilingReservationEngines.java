package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public final class FilingReservationEngines {
    private FilingReservationEngines() {}

    public static FilingReservationEngine defaultFilingReservationEngine() {
        return new FilingReservationEngine(
                new ArrayList<>(List.of(
                        new FilingReservationTenorDaysOffsetAdjuster(0.1),
                        new CapFilingReservationAdjuster(9149.0),
                        new PercentFilingReservationAdjuster(0.2),
                        new MinimumFilingReservationAdjuster(10.4))),
                new ArrayList<>(),
                0.4,
                55369.0);
    }
}
