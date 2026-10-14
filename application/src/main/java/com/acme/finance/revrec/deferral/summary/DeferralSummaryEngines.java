package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralSummaryEngines {
    private DeferralSummaryEngines() {}

    public static DeferralSummaryEngine defaultDeferralSummaryEngine(Registry flags) {
        return new DeferralSummaryEngine(
                new ArrayList<>(List.of(
                        new TieredDeferralSummaryAdjuster(
                                new ArrayList<>(List.of(1189.0, 3914.0, 5197.0)),
                                new ArrayList<>(List.of(0.8, 0.91, 1.08))),
                        new DeferralSummaryScoreOffsetAdjuster(1.87),
                        new CapDeferralSummaryAdjuster(41399.0),
                        new FlaggedDeferralSummaryAdjuster(flags, "deferral-summary-global", 5.8),
                        new MinimumDeferralSummaryAdjuster(39.3))),
                new ArrayList<>(),
                4.9,
                73390.6);
    }
}
