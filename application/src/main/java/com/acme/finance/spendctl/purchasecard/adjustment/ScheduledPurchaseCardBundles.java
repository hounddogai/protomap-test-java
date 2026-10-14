package com.acme.finance.spendctl.purchasecard.adjustment;

public final class ScheduledPurchaseCardBundles {
    private ScheduledPurchaseCardBundles() {}

    /** Starts a scheduled purchase card bundle in status created. */
    public static ScheduledPurchaseCardBundle newScheduledPurchaseCardBundle(String code, String name) {
        return new ScheduledPurchaseCardBundle(code, name, "", 0, "", ScheduledPurchaseCardBundleStatus.CREATED);
    }
}
