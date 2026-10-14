package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultDeferralSegmentEngines {
    private DefaultDeferralSegmentEngines() {}

    public static DefaultDeferralSegmentEngine defaultDefaultDeferralSegmentEngine(Registry flags) {
        return new DefaultDeferralSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultDeferralSegmentAdjuster(5.0),
                        new FlaggedDefaultDeferralSegmentAdjuster(flags, "default-deferral-segment-weighted", -0.5),
                        new PercentDefaultDeferralSegmentAdjuster(22.4),
                        new SegmentDefaultDeferralSegmentAdjuster(new HashMap<>(Map.of("north", 1.4, "east", 1.21))),
                        new CapDefaultDeferralSegmentAdjuster(20060.0))),
                new ArrayList<>(),
                4.1,
                76451.4);
    }
}
