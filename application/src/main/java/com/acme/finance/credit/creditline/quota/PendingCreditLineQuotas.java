package com.acme.finance.credit.creditline.quota;

public final class PendingCreditLineQuotas {
    private PendingCreditLineQuotas() {}

    /** Starts a pending credit line quota in status requested. */
    public static PendingCreditLineQuota newPendingCreditLineQuota(String code, String name) {
        return new PendingCreditLineQuota(
                code,
                name,
                "",
                0.0,
                false,
                0,
                false,
                0.0,
                "",
                PendingCreditLineQuotaStatus.REQUESTED);
    }
}
