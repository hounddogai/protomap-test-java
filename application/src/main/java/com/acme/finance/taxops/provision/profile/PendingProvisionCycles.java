package com.acme.finance.taxops.provision.profile;

public final class PendingProvisionCycles {
    private PendingProvisionCycles() {}

    /** Starts a pending provision cycle in status requested. */
    public static PendingProvisionCycle newPendingProvisionCycle(String code, String title) {
        return new PendingProvisionCycle(code, title, "", 0.0, 0.0, "", PendingProvisionCycleStatus.REQUESTED);
    }
}
