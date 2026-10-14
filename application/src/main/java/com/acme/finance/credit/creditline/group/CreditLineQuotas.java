package com.acme.finance.credit.creditline.group;

public final class CreditLineQuotas {
    private CreditLineQuotas() {}

    /** Starts a credit line quota in status idle. */
    public static CreditLineQuota newCreditLineQuota(String code, String title) {
        return new CreditLineQuota(code, title, false, 0.0, 0.0, 0.0, "", CreditLineQuotaStatus.IDLE);
    }
}
