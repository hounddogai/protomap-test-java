package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingSlotWorkflows {
    private BillingSlotWorkflows() {}

    public static BillingSlotDesk newBillingSlotDesk(BillingSlotStore store, Clock clock) {
        return new BillingSlotDesk(store, BillingSlotRules.defaultBillingSlotValidator(), clock, new ArrayList<>());
    }
}
