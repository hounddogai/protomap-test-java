package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralDigestEngines {
    private DeferralDigestEngines() {}

    public static DeferralDigestEngine defaultDeferralDigestEngine(Registry flags) {
        return new DeferralDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedDeferralDigestAdjuster(flags, "deferral-digest-rolling", -0.3),
                        new CapDeferralDigestAdjuster(20172.0),
                        new MinimumDeferralDigestAdjuster(19.4),
                        new PercentDeferralDigestAdjuster(-16.0),
                        new RoundingDeferralDigestAdjuster(0.1),
                        new CountryDeferralDigestAdjuster(new HashMap<>(Map.of("north", 0.98))))),
                new ArrayList<>(),
                4.2,
                16710.8);
    }
}
