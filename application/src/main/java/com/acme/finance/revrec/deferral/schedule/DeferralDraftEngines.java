package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralDraftEngines {
    private DeferralDraftEngines() {}

    public static DeferralDraftEngine defaultDeferralDraftEngine(Registry flags) {
        return new DeferralDraftEngine(
                new ArrayList<>(List.of(
                        new CapDeferralDraftAdjuster(47202.0),
                        new MinimumDeferralDraftAdjuster(36.2),
                        new TieredDeferralDraftAdjuster(
                                new ArrayList<>(List.of(730.0, 1559.0, 4387.0, 9964.0)),
                                new ArrayList<>(List.of(1.0, 1.1, 0.84, 1.18))),
                        new FlaggedDeferralDraftAdjuster(flags, "deferral-draft-legacy", -2.3),
                        new CountryDeferralDraftAdjuster(new HashMap<>(Map.of("south", 1.13, "west", 1.06))),
                        new PercentDeferralDraftAdjuster(-23.5))),
                new ArrayList<>(),
                4.4,
                91189.0);
    }
}
