package com.acme.finance.fpna.variance.bundle;

public final class VarianceQuotas {
    private VarianceQuotas() {}

    /** Starts a variance quota in status proposed. */
    public static VarianceQuota newVarianceQuota(String code, String name) {
        return new VarianceQuota(code, name, 0.0, 0.0, 0, 0, 0.0, 0, "", VarianceQuotaStatus.PROPOSED);
    }
}
