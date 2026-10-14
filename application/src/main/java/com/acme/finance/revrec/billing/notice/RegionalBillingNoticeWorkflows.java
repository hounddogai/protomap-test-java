package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalBillingNoticeWorkflows {
    private RegionalBillingNoticeWorkflows() {}

    public static RegionalBillingNoticeDesk newRegionalBillingNoticeDesk(RegionalBillingNoticeStore store, Clock clock) {
        return new RegionalBillingNoticeDesk(
                store,
                RegionalBillingNoticeRules.defaultRegionalBillingNoticeValidator(),
                clock,
                new ArrayList<>(),
                RegionalBillingNoticeEngines.defaultRegionalBillingNoticeEngine());
    }
}
