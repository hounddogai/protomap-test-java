package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.HashMap;

public final class BillingAssignments {
    private BillingAssignments() {}

    /** Starts a billing assignment in status proposed. */
    public static BillingAssignment newBillingAssignment(String code, String title) {
        return new BillingAssignment(
                code,
                title,
                "",
                "",
                new ArrayList<>(),
                0,
                "",
                new HashMap<>(),
                BillingAssignmentStatus.PROPOSED);
    }
}
