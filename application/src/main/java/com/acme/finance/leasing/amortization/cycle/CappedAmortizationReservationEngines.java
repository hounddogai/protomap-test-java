package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAmortizationReservationEngines {
    private CappedAmortizationReservationEngines() {}

    public static CappedAmortizationReservationEngine defaultCappedAmortizationReservationEngine(Registry flags) {
        return new CappedAmortizationReservationEngine(
                new ArrayList<>(List.of(
                        new LabelCappedAmortizationReservationAdjuster(new HashMap<>(Map.of("central", 1.07))),
                        new FlaggedCappedAmortizationReservationAdjuster(
                                flags,
                                "capped-amortization-reservation-weighted",
                                -2.3),
                        new CapCappedAmortizationReservationAdjuster(25589.0),
                        new RoundingCappedAmortizationReservationAdjuster(0.1))),
                new ArrayList<>(),
                2.5,
                33035.6);
    }
}
