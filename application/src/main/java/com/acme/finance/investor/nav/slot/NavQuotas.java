package com.acme.finance.investor.nav.slot;

public final class NavQuotas {
    private NavQuotas() {}

    /** Starts a nav quota in status requested. */
    public static NavQuota newNavQuota(String code, String label) {
        return new NavQuota(code, label, "", 0.0, 0, "", "", false, "", NavQuotaStatus.REQUESTED);
    }
}
