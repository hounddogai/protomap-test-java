package com.acme.finance.revrec.billing.quota;

public final class BillingQuotas {
    private BillingQuotas() {}

    /** Starts a billing quota in status requested. */
    public static BillingQuota newBillingQuota(String code, String title) {
        return new BillingQuota(code, title, 0, "", 0, 0, BillingQuotaStatus.REQUESTED);
    }
}
