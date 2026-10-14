package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;

public final class PendingBankStatementClaims {
    private PendingBankStatementClaims() {}

    /** Starts a pending bank statement claim in status idle. */
    public static PendingBankStatementClaim newPendingBankStatementClaim(String code, String label) {
        return new PendingBankStatementClaim(
                code,
                label,
                0,
                "",
                0,
                "",
                new ArrayList<>(),
                PendingBankStatementClaimStatus.IDLE);
    }
}
