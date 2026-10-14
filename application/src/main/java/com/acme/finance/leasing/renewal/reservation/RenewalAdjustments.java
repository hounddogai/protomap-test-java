package com.acme.finance.leasing.renewal.reservation;

import java.util.HashMap;

public final class RenewalAdjustments {
    private RenewalAdjustments() {}

    /** Starts a renewal adjustment in status open. */
    public static RenewalAdjustment newRenewalAdjustment(String code, String title) {
        return new RenewalAdjustment(
                code,
                title,
                0.0,
                "",
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                0,
                0,
                "",
                RenewalAdjustmentStatus.OPEN);
    }
}
