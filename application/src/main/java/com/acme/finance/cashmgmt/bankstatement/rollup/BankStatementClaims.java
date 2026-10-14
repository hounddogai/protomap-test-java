package com.acme.finance.cashmgmt.bankstatement.rollup;

public final class BankStatementClaims {
    private BankStatementClaims() {}

    /** Starts a bank statement claim in status draft. */
    public static BankStatementClaim newBankStatementClaim(String code, String name) {
        return new BankStatementClaim(code, name, false, 0, 0.0, "", "", 0.0, 0.0, "", BankStatementClaimStatus.DRAFT);
    }
}
