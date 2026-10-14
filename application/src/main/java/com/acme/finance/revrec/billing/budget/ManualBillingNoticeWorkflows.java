package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualBillingNoticeWorkflows {
    private ManualBillingNoticeWorkflows() {}

    public static ManualBillingNoticeDesk newManualBillingNoticeDesk(ManualBillingNoticeStore store, Clock clock) {
        return new ManualBillingNoticeDesk(
                store,
                ManualBillingNoticeRules.defaultManualBillingNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
