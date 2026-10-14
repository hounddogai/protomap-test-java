package com.acme.finance.cashmgmt.cashposition.positionquota;

public final class FallbackCashPositionQuotas {
    private FallbackCashPositionQuotas() {}

    /** Starts a fallback cash position quota in status open. */
    public static FallbackCashPositionQuota newFallbackCashPositionQuota(String code, String label) {
        return new FallbackCashPositionQuota(code, label, 0, 0.0, 0, "", 0, FallbackCashPositionQuotaStatus.OPEN);
    }
}
