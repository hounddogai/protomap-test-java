package com.acme.finance.cashmgmt.bankstatement.digest;

public final class BankStatementDigests {
    private BankStatementDigests() {}

    /** Starts a bank statement digest in status draft. */
    public static BankStatementDigest newBankStatementDigest(String code, String label) {
        return new BankStatementDigest(code, label, 0, 0.0, 0, "", "", "", 0.0, 0.0, BankStatementDigestStatus.DRAFT);
    }
}
