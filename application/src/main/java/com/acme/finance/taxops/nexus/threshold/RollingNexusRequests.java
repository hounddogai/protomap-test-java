package com.acme.finance.taxops.nexus.threshold;

public final class RollingNexusRequests {
    private RollingNexusRequests() {}

    /** Starts a rolling nexus request in status proposed. */
    public static RollingNexusRequest newRollingNexusRequest(String code, String title) {
        return new RollingNexusRequest(code, title, 0, 0.0, "", RollingNexusRequestStatus.PROPOSED);
    }
}
