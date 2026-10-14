package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTaxReturnReviewEngines {
    private ScheduledTaxReturnReviewEngines() {}

    public static ScheduledTaxReturnReviewEngine defaultScheduledTaxReturnReviewEngine() {
        return new ScheduledTaxReturnReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledTaxReturnReviewAdjuster(0.2),
                        new TitleScheduledTaxReturnReviewAdjuster(new HashMap<>(Map.of("central", 1.37))),
                        new CapScheduledTaxReturnReviewAdjuster(37326.0),
                        new RoundingScheduledTaxReturnReviewAdjuster(0.5))),
                new ArrayList<>(),
                1.6,
                9040.5);
    }
}
