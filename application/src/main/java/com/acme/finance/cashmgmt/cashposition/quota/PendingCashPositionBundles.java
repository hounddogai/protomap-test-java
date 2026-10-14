package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;

public final class PendingCashPositionBundles {
    private PendingCashPositionBundles() {}

    /** Starts a pending cash position bundle in status proposed. */
    public static PendingCashPositionBundle newPendingCashPositionBundle(String code, String title) {
        return new PendingCashPositionBundle(
                code,
                title,
                0.0,
                false,
                0.0,
                0,
                false,
                0,
                new ArrayList<>(),
                0.0,
                PendingCashPositionBundleStatus.PROPOSED);
    }
}
