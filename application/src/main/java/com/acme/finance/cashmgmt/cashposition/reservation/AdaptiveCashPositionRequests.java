package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.HashMap;

public final class AdaptiveCashPositionRequests {
    private AdaptiveCashPositionRequests() {}

    /** Starts a adaptive cash position request in status created. */
    public static AdaptiveCashPositionRequest newAdaptiveCashPositionRequest(String code, String label) {
        return new AdaptiveCashPositionRequest(
                code,
                label,
                0.0,
                "",
                new HashMap<>(),
                0.0,
                AdaptiveCashPositionRequestStatus.CREATED);
    }
}
