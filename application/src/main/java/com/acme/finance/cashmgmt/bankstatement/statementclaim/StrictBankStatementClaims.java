package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public final class StrictBankStatementClaims {
    private StrictBankStatementClaims() {}

    /** Starts a strict bank statement claim in status open. */
    public static StrictBankStatementClaim newStrictBankStatementClaim(String code, String name) {
        return new StrictBankStatementClaim(code, name, 0, 0, "", 0, "", StrictBankStatementClaimStatus.OPEN);
    }
}
