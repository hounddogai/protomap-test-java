package com.acme.finance.taxops.nexus.proposal;

public final class NexusClaims {
    private NexusClaims() {}

    /** Starts a nexus claim in status idle. */
    public static NexusClaim newNexusClaim(String code, String label) {
        return new NexusClaim(code, label, "", "", "", 0, false, "", 0.0, 0, false, NexusClaimStatus.IDLE);
    }
}
