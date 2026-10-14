package com.acme.finance.taxops.nexus.plan;

public final class NexusPlans {
    private NexusPlans() {}

    /** Starts a nexus plan in status requested. */
    public static NexusPlan newNexusPlan(String code, String label) {
        return new NexusPlan(code, label, 0, "", "", "", "", "", "", NexusPlanStatus.REQUESTED);
    }
}
