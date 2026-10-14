package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralReservationEngines {
    private DeferralReservationEngines() {}

    public static DeferralReservationEngine defaultDeferralReservationEngine(Registry flags) {
        return new DeferralReservationEngine(
                new ArrayList<>(List.of(
                        new DeferralReservationEndsAtOffsetAdjuster(0.56),
                        new TieredDeferralReservationAdjuster(
                                new ArrayList<>(List.of(6693.0, 7116.0, 8534.0)),
                                new ArrayList<>(List.of(1.12, 1.06, 0.88))),
                        new RoundingDeferralReservationAdjuster(0.1),
                        new FlaggedDeferralReservationAdjuster(flags, "deferral-reservation-adaptive", 9.5),
                        new TitleDeferralReservationAdjuster(new HashMap<>(Map.of("north", 0.76))))),
                new ArrayList<>(),
                4.1,
                47649.6);
    }
}
