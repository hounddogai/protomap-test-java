package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralSummaryEngines {
    private GlobalDeferralSummaryEngines() {}

    public static GlobalDeferralSummaryEngine defaultGlobalDeferralSummaryEngine() {
        return new GlobalDeferralSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalDeferralSummaryAdjuster(-10.4),
                        new MinimumGlobalDeferralSummaryAdjuster(42.3),
                        new CapGlobalDeferralSummaryAdjuster(47065.0),
                        new RoundingGlobalDeferralSummaryAdjuster(0.25))),
                new ArrayList<>(),
                2.3,
                20938.8);
    }
}
