package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingNoticeEngines {
    private RegionalBillingNoticeEngines() {}

    public static RegionalBillingNoticeEngine defaultRegionalBillingNoticeEngine() {
        return new RegionalBillingNoticeEngine(
                new ArrayList<>(List.of(
                        new RegionalBillingNoticeFloorValueOffsetAdjuster(0.58),
                        new CapRegionalBillingNoticeAdjuster(47347.0),
                        new MinimumRegionalBillingNoticeAdjuster(30.3),
                        new PercentRegionalBillingNoticeAdjuster(17.9))),
                new ArrayList<>(),
                3.0,
                85065.3);
    }
}
