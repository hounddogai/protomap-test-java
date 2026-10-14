package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCashPositionQuotaEngines {
    private LegacyCashPositionQuotaEngines() {}

    public static LegacyCashPositionQuotaEngine defaultLegacyCashPositionQuotaEngine(Registry flags) {
        return new LegacyCashPositionQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyCashPositionQuotaAdjuster(0.25),
                        new MinimumLegacyCashPositionQuotaAdjuster(24.8),
                        new CountryLegacyCashPositionQuotaAdjuster(
                                new HashMap<>(Map.of("online", 0.92, "north", 0.82, "south", 1.33))),
                        new FlaggedLegacyCashPositionQuotaAdjuster(flags, "legacy-cash-position-quota-capped", 5.6),
                        new PercentLegacyCashPositionQuotaAdjuster(8.0))),
                new ArrayList<>(),
                3.8,
                56489.3);
    }
}
