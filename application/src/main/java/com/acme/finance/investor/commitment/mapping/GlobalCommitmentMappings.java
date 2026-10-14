package com.acme.finance.investor.commitment.mapping;

public final class GlobalCommitmentMappings {
    private GlobalCommitmentMappings() {}

    /** Starts a global commitment mapping in status created. */
    public static GlobalCommitmentMapping newGlobalCommitmentMapping(String code, String title) {
        return new GlobalCommitmentMapping(code, title, "", "", false, 0.0, "", GlobalCommitmentMappingStatus.CREATED);
    }
}
