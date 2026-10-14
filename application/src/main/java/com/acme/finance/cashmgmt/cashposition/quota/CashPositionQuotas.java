package com.acme.finance.cashmgmt.cashposition.quota;

public final class CashPositionQuotas {
    private CashPositionQuotas() {}

    /** Starts a cash position quota in status idle. */
    public static CashPositionQuota newCashPositionQuota(String code, String title) {
        return new CashPositionQuota(code, title, "", "", 0.0, "", "", false, CashPositionQuotaStatus.IDLE);
    }
}
