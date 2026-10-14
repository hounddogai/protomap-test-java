package com.acme.finance.revrec.billing.allocation;

import java.util.HashMap;

public final class BillingMappings {
    private BillingMappings() {}

    /** Starts a billing mapping in status requested. */
    public static BillingMapping newBillingMapping(String code, String name) {
        return new BillingMapping(code, name, 0, new HashMap<>(), "", "", "", "", 0.0, BillingMappingStatus.REQUESTED);
    }
}
