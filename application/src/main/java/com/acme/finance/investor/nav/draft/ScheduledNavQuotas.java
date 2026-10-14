package com.acme.finance.investor.nav.draft;

public final class ScheduledNavQuotas {
    private ScheduledNavQuotas() {}

    /** Starts a scheduled nav quota in status planned. */
    public static ScheduledNavQuota newScheduledNavQuota(String code, String name) {
        return new ScheduledNavQuota(code, name, "", "", "", 0, 0.0, 0, ScheduledNavQuotaStatus.PLANNED);
    }
}
