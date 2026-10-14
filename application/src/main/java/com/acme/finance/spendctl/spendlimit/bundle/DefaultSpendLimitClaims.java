package com.acme.finance.spendctl.spendlimit.bundle;

public final class DefaultSpendLimitClaims {
    private DefaultSpendLimitClaims() {}

    /** Starts a default spend limit claim in status planned. */
    public static DefaultSpendLimitClaim newDefaultSpendLimitClaim(String code, String label) {
        return new DefaultSpendLimitClaim(code, label, 0.0, "", 0, "", 0, DefaultSpendLimitClaimStatus.PLANNED);
    }
}
