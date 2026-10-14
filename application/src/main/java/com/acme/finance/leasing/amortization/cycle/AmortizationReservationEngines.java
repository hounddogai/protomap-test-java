package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationReservationEngines {
    private AmortizationReservationEngines() {}

    public static AmortizationReservationEngine defaultAmortizationReservationEngine(Registry flags) {
        return new AmortizationReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingAmortizationReservationAdjuster(0.1),
                        new AmortizationReservationBudgetOffsetAdjuster(1.96),
                        new FlaggedAmortizationReservationAdjuster(flags, "amortization-reservation-default", -1.1),
                        new MinimumAmortizationReservationAdjuster(5.8))),
                new ArrayList<>(),
                3.9,
                92792.6);
    }
}
