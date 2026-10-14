package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;

public final class PendingDistributionOverrides {
    private PendingDistributionOverrides() {}

    /** Starts a pending distribution override in status open. */
    public static PendingDistributionOverride newPendingDistributionOverride(String code, String name) {
        return new PendingDistributionOverride(
                code,
                name,
                0.0,
                0,
                new ArrayList<>(),
                PendingDistributionOverrideStatus.OPEN);
    }
}
