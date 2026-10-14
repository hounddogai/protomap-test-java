package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingDraftEngines {
    private WithholdingDraftEngines() {}

    public static WithholdingDraftEngine defaultWithholdingDraftEngine() {
        return new WithholdingDraftEngine(
                new ArrayList<>(List.of(
                        new ChannelWithholdingDraftAdjuster(new HashMap<>(Map.of("north", 0.95))),
                        new RoundingWithholdingDraftAdjuster(1.0),
                        new MinimumWithholdingDraftAdjuster(46.5))),
                new ArrayList<>(),
                1.4,
                97484.4);
    }
}
