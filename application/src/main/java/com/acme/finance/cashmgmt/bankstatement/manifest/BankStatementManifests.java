package com.acme.finance.cashmgmt.bankstatement.manifest;

public final class BankStatementManifests {
    private BankStatementManifests() {}

    /** Starts a bank statement manifest in status created. */
    public static BankStatementManifest newBankStatementManifest(String code, String label) {
        return new BankStatementManifest(
                code,
                label,
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                0.0,
                false,
                BankStatementManifestStatus.CREATED);
    }
}
