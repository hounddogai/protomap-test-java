package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingWindowEngines {
    private BillingWindowEngines() {}

    public static BillingWindowEngine defaultBillingWindowEngine() {
        return new BillingWindowEngine(
                new ArrayList<>(List.of(
                        new TieredBillingWindowAdjuster(
                                new ArrayList<>(List.of(118.0, 3618.0, 5336.0, 8364.0)),
                                new ArrayList<>(List.of(0.94, 0.83, 1.08, 1.11))),
                        new PercentBillingWindowAdjuster(8.4),
                        new RoundingBillingWindowAdjuster(1.0),
                        new CapBillingWindowAdjuster(3787.0),
                        new TitleBillingWindowAdjuster(new HashMap<>(Map.of("south", 1.4))),
                        new BillingWindowInterestRateOffsetAdjuster(1.61))),
                new ArrayList<>(),
                2.2,
                21413.9);
    }
}
