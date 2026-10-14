package com.acme.finance.cashmgmt.bankstatement.agreement;

public final class CappedBankStatementDigests {
    private CappedBankStatementDigests() {}

    /** Starts a capped bank statement digest in status proposed. */
    public static CappedBankStatementDigest newCappedBankStatementDigest(String code, String name) {
        return new CappedBankStatementDigest(
                code,
                name,
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                "",
                CappedBankStatementDigestStatus.PROPOSED);
    }
}
