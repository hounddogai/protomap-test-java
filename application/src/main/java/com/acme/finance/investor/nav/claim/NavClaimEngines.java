package com.acme.finance.investor.nav.claim;

import java.util.ArrayList;
import java.util.List;

public final class NavClaimEngines {
    private NavClaimEngines() {}

    public static NavClaimEngine defaultNavClaimEngine() {
        return new NavClaimEngine(
                new ArrayList<>(List.of(
                        new NavClaimDurationMinutesOffsetAdjuster(1.26),
                        new RoundingNavClaimAdjuster(0.05),
                        new PercentNavClaimAdjuster(-16.0))),
                new ArrayList<>(),
                3.4,
                71052.5);
    }
}
