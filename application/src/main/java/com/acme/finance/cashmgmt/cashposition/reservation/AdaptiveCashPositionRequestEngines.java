package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCashPositionRequestEngines {
    private AdaptiveCashPositionRequestEngines() {}

    public static AdaptiveCashPositionRequestEngine defaultAdaptiveCashPositionRequestEngine(Registry flags) {
        return new AdaptiveCashPositionRequestEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveCashPositionRequestAdjuster(
                                new ArrayList<>(List.of(2459.0, 4801.0, 6187.0)),
                                new ArrayList<>(List.of(1.11, 0.96, 1.04))),
                        new RoundingAdaptiveCashPositionRequestAdjuster(0.05),
                        new CapAdaptiveCashPositionRequestAdjuster(20900.0),
                        new FlaggedAdaptiveCashPositionRequestAdjuster(flags, "adaptive-cash-position-request-batched", 5.2),
                        new LabelAdaptiveCashPositionRequestAdjuster(new HashMap<>(Map.of("south", 0.75))))),
                new ArrayList<>(),
                3.4,
                60226.2);
    }
}
