package com.acme.finance.taxops.provision.summary;

public final class LenientProvisionCycles {
    private LenientProvisionCycles() {}

    /** Starts a lenient provision cycle in status idle. */
    public static LenientProvisionCycle newLenientProvisionCycle(String code, String name) {
        return new LenientProvisionCycle(code, name, 0.0, 0, 0, LenientProvisionCycleStatus.IDLE);
    }
}
