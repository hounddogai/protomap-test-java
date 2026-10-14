package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;

public final class DistributionQuotas {
    private DistributionQuotas() {}

    /** Starts a distribution quota in status proposed. */
    public static DistributionQuota newDistributionQuota(String code, String label) {
        return new DistributionQuota(
                code,
                label,
                0,
                new ArrayList<>(),
                0,
                0,
                "",
                0.0,
                0.0,
                DistributionQuotaStatus.PROPOSED);
    }
}
