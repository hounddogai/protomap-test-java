package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitReservationEngines {
    private SpendLimitReservationEngines() {}

    public static SpendLimitReservationEngine defaultSpendLimitReservationEngine(Registry flags) {
        return new SpendLimitReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingSpendLimitReservationAdjuster(1.0),
                        new PercentSpendLimitReservationAdjuster(0.6),
                        new FlaggedSpendLimitReservationAdjuster(flags, "spend-limit-reservation-fallback", -5.0))),
                new ArrayList<>(),
                0.8,
                65097.9);
    }
}
