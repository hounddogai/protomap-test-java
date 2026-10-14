package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;

public final class AdaptiveReceiptRequests {
    private AdaptiveReceiptRequests() {}

    /** Starts a adaptive receipt request in status created. */
    public static AdaptiveReceiptRequest newAdaptiveReceiptRequest(String code, String name) {
        return new AdaptiveReceiptRequest(
                code,
                name,
                0,
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                AdaptiveReceiptRequestStatus.CREATED);
    }
}
