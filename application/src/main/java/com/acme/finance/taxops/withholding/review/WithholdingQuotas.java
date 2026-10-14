package com.acme.finance.taxops.withholding.review;

public final class WithholdingQuotas {
    private WithholdingQuotas() {}

    /** Starts a withholding quota in status draft. */
    public static WithholdingQuota newWithholdingQuota(String code, String name) {
        return new WithholdingQuota(code, name, false, "", 0, WithholdingQuotaStatus.DRAFT);
    }
}
