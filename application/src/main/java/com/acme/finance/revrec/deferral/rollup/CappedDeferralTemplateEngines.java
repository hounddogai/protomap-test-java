package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedDeferralTemplateEngines {
    private CappedDeferralTemplateEngines() {}

    public static CappedDeferralTemplateEngine defaultCappedDeferralTemplateEngine(Registry flags) {
        return new CappedDeferralTemplateEngine(
                new ArrayList<>(List.of(
                        new NameCappedDeferralTemplateAdjuster(
                                new HashMap<>(Map.of("central", 0.79, "north", 0.87, "online", 0.81))),
                        new FlaggedCappedDeferralTemplateAdjuster(flags, "capped-deferral-template-legacy", 2.5),
                        new RoundingCappedDeferralTemplateAdjuster(1.0),
                        new MinimumCappedDeferralTemplateAdjuster(36.9),
                        new CapCappedDeferralTemplateAdjuster(43057.0))),
                new ArrayList<>(),
                1.3,
                52696.6);
    }
}
