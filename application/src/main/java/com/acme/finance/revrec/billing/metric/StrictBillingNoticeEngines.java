package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBillingNoticeEngines {
    private StrictBillingNoticeEngines() {}

    public static StrictBillingNoticeEngine defaultStrictBillingNoticeEngine() {
        return new StrictBillingNoticeEngine(
                new ArrayList<>(List.of(
                        new LabelStrictBillingNoticeAdjuster(new HashMap<>(Map.of("west", 1.02, "south", 0.96))),
                        new RoundingStrictBillingNoticeAdjuster(1.0),
                        new StrictBillingNoticeGraceDaysOffsetAdjuster(1.24))),
                new ArrayList<>(),
                1.1,
                79701.0);
    }
}
