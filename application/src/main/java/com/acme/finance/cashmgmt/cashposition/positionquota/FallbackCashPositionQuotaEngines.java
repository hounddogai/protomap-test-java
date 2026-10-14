package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCashPositionQuotaEngines {
    private FallbackCashPositionQuotaEngines() {}

    public static FallbackCashPositionQuotaEngine defaultFallbackCashPositionQuotaEngine(Registry flags) {
        return new FallbackCashPositionQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackCashPositionQuotaAdjuster(flags, "fallback-cash-position-quota-pending", -3.1),
                        new TieredFallbackCashPositionQuotaAdjuster(
                                new ArrayList<>(List.of(7595.0, 8571.0, 8698.0)),
                                new ArrayList<>(List.of(1.01, 0.9, 1.12))),
                        new LabelFallbackCashPositionQuotaAdjuster(new HashMap<>(Map.of("online", 0.78, "east", 0.96))))),
                new ArrayList<>(),
                4.4,
                26067.8);
    }
}
