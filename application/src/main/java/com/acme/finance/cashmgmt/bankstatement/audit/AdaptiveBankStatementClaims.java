package com.acme.finance.cashmgmt.bankstatement.audit;

public final class AdaptiveBankStatementClaims {
    private AdaptiveBankStatementClaims() {}

    /** Starts a adaptive bank statement claim in status planned. */
    public static AdaptiveBankStatementClaim newAdaptiveBankStatementClaim(String code, String title) {
        return new AdaptiveBankStatementClaim(
                code,
                title,
                0.0,
                false,
                "",
                0.0,
                0,
                "",
                0,
                AdaptiveBankStatementClaimStatus.PLANNED);
    }
}
