package com.acme.finance.investor.commitment.score;

public final class CappedCommitmentMappings {
    private CappedCommitmentMappings() {}

    /** Starts a capped commitment mapping in status planned. */
    public static CappedCommitmentMapping newCappedCommitmentMapping(String code, String name) {
        return new CappedCommitmentMapping(
                code,
                name,
                0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                "",
                CappedCommitmentMappingStatus.PLANNED);
    }
}
