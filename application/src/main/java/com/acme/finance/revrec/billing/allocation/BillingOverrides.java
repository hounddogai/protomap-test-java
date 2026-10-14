package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;

public final class BillingOverrides {
    private BillingOverrides() {}

    /** Starts a billing override in status requested. */
    public static BillingOverride newBillingOverride(String code, String name) {
        return new BillingOverride(
                code,
                name,
                0,
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                "",
                "",
                BillingOverrideStatus.REQUESTED);
    }
}
