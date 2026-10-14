package com.acme.finance.taxops.nexus.adjustment;

public final class PrimaryNexusQuotas {
    private PrimaryNexusQuotas() {}

    /** Starts a primary nexus quota in status proposed. */
    public static PrimaryNexusQuota newPrimaryNexusQuota(String code, String name) {
        return new PrimaryNexusQuota(code, name, false, "", 0, false, "", 0, 0, PrimaryNexusQuotaStatus.PROPOSED);
    }
}
