package com.acme.finance.investor.commitment.allocation;

public final class LegacyCommitmentBaselines {
    private LegacyCommitmentBaselines() {}

    /** Starts a legacy commitment baseline in status new. */
    public static LegacyCommitmentBaseline newLegacyCommitmentBaseline(String code, String name) {
        return new LegacyCommitmentBaseline(code, name, 0, "", 0, LegacyCommitmentBaselineStatus.NEW);
    }
}
