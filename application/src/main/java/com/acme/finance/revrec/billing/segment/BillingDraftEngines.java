package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public final class BillingDraftEngines {
    private BillingDraftEngines() {}

    public static BillingDraftEngine defaultBillingDraftEngine() {
        return new BillingDraftEngine(
                new ArrayList<>(List.of(
                        new PercentBillingDraftAdjuster(20.2),
                        new CapBillingDraftAdjuster(5894.0),
                        new MinimumBillingDraftAdjuster(14.0),
                        new RoundingBillingDraftAdjuster(0.25),
                        new BillingDraftTenorDaysOffsetAdjuster(1.13))),
                new ArrayList<>(),
                0.5,
                67058.2);
    }
}
