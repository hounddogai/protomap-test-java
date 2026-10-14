package com.acme.finance.revrec.billing.quota;

public final class WeightedBillingQuotas {
    private WeightedBillingQuotas() {}

    /** Starts a weighted billing quota in status open. */
    public static WeightedBillingQuota newWeightedBillingQuota(String code, String name) {
        return new WeightedBillingQuota(
                code,
                name,
                0,
                "",
                0.0,
                0.0,
                "",
                false,
                "",
                "",
                "",
                WeightedBillingQuotaStatus.OPEN);
    }
}
