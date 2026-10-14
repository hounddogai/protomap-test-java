package com.acme.finance.taxops.provision.allocation;

public final class ProvisionCycles {
    private ProvisionCycles() {}

    /** Starts a provision cycle in status idle. */
    public static ProvisionCycle newProvisionCycle(String code, String label) {
        return new ProvisionCycle(code, label, 0, 0, 0.0, 0.0, ProvisionCycleStatus.IDLE);
    }
}
