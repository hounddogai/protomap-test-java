package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingAuditWorkflows {
    private FilingAuditWorkflows() {}

    public static FilingAuditDesk newFilingAuditDesk(FilingAuditStore store, Clock clock) {
        return new FilingAuditDesk(store, FilingAuditRules.defaultFilingAuditValidator(), clock, new ArrayList<>());
    }
}
