package com.acme.finance.cashmgmt.bankstatement.claim;

public final class ScheduledBankStatementClaims {
    private ScheduledBankStatementClaims() {}

    /** Starts a scheduled bank statement claim in status proposed. */
    public static ScheduledBankStatementClaim newScheduledBankStatementClaim(String code, String label) {
        return new ScheduledBankStatementClaim(
                code,
                label,
                0,
                0.0,
                "",
                "",
                false,
                "",
                ScheduledBankStatementClaimStatus.PROPOSED);
    }
}
