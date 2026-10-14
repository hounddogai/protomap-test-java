package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackLimitBreachCheckpointEngines {
    private FallbackLimitBreachCheckpointEngines() {}

    public static FallbackLimitBreachCheckpointEngine defaultFallbackLimitBreachCheckpointEngine(Registry flags) {
        return new FallbackLimitBreachCheckpointEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackLimitBreachCheckpointAdjuster(
                                flags,
                                "fallback-limit-breach-checkpoint-adaptive",
                                -3.1),
                        new MinimumFallbackLimitBreachCheckpointAdjuster(13.5),
                        new RoundingFallbackLimitBreachCheckpointAdjuster(5.0),
                        new FallbackLimitBreachCheckpointBookingDateOffsetAdjuster(0.39),
                        new CapFallbackLimitBreachCheckpointAdjuster(20177.0))),
                new ArrayList<>(),
                2.5,
                77833.5);
    }
}
