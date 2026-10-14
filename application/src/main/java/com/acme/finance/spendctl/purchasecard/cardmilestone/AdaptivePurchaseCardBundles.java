package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;

public final class AdaptivePurchaseCardBundles {
    private AdaptivePurchaseCardBundles() {}

    /** Starts a adaptive purchase card bundle in status created. */
    public static AdaptivePurchaseCardBundle newAdaptivePurchaseCardBundle(String code, String label) {
        return new AdaptivePurchaseCardBundle(
                code,
                label,
                0.0,
                0,
                0,
                0.0,
                new ArrayList<>(),
                new HashMap<>(),
                false,
                0,
                AdaptivePurchaseCardBundleStatus.CREATED);
    }
}
