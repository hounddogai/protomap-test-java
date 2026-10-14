package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingSegmentWorkflows {
    private BillingSegmentWorkflows() {}

    public static BillingSegmentService newBillingSegmentService(BillingSegmentStore store, Clock clock) {
        return new BillingSegmentService(
                store,
                BillingSegmentRules.defaultBillingSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
