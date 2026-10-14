package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRightOfUseQuotaEngines {
    private AdaptiveRightOfUseQuotaEngines() {}

    public static AdaptiveRightOfUseQuotaEngine defaultAdaptiveRightOfUseQuotaEngine() {
        return new AdaptiveRightOfUseQuotaEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveRightOfUseQuotaAdjuster(26532.0),
                        new PercentAdaptiveRightOfUseQuotaAdjuster(-22.4),
                        new AdaptiveRightOfUseQuotaMarginOffsetAdjuster(0.92),
                        new MinimumAdaptiveRightOfUseQuotaAdjuster(8.2))),
                new ArrayList<>(),
                1.8,
                12740.7);
    }
}
