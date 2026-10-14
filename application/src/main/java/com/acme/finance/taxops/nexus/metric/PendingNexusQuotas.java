package com.acme.finance.taxops.nexus.metric;

public final class PendingNexusQuotas {
    private PendingNexusQuotas() {}

    /** Starts a pending nexus quota in status idle. */
    public static PendingNexusQuota newPendingNexusQuota(String code, String name) {
        return new PendingNexusQuota(code, name, 0.0, 0, false, 0, 0.0, 0, "", 0.0, PendingNexusQuotaStatus.IDLE);
    }
}
