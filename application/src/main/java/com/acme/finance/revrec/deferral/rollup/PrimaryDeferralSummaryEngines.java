package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryDeferralSummaryEngines {
    private PrimaryDeferralSummaryEngines() {}

    public static PrimaryDeferralSummaryEngine defaultPrimaryDeferralSummaryEngine() {
        return new PrimaryDeferralSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryDeferralSummaryAdjuster(1.0),
                        new PercentPrimaryDeferralSummaryAdjuster(-20.7),
                        new LabelPrimaryDeferralSummaryAdjuster(new HashMap<>(Map.of("south", 1.2, "retail", 1.28))))),
                new ArrayList<>(),
                0.5,
                28768.0);
    }
}
