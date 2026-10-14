package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BillingEntryWorkflows {
    private BillingEntryWorkflows() {}

    public static BillingEntryDesk newBillingEntryDesk(BillingEntryStore store, Clock clock) {
        return new BillingEntryDesk(store, BillingEntryRules.defaultBillingEntryValidator(), clock, new ArrayList<>());
    }
}
