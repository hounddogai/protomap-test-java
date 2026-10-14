package com.acme.finance.taxops.nexus.budget;

public final class NexusQuotas {
    private NexusQuotas() {}

    /** Starts a nexus quota in status requested. */
    public static NexusQuota newNexusQuota(String code, String name) {
        return new NexusQuota(code, name, 0.0, 0, "", 0, 0, "", NexusQuotaStatus.REQUESTED);
    }
}
