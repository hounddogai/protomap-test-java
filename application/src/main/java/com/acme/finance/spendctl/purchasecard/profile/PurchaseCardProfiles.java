package com.acme.finance.spendctl.purchasecard.profile;

import java.util.HashMap;

public final class PurchaseCardProfiles {
    private PurchaseCardProfiles() {}

    /** Starts a purchase card profile in status idle. */
    public static PurchaseCardProfile newPurchaseCardProfile(String code, String label) {
        return new PurchaseCardProfile(
                code,
                label,
                0,
                0.0,
                0,
                0,
                "",
                new HashMap<>(),
                "",
                false,
                0,
                PurchaseCardProfileStatus.IDLE);
    }
}
