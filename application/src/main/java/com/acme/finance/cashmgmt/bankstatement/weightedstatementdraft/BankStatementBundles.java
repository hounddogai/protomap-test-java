package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public final class BankStatementBundles {
    private BankStatementBundles() {}

    /** Starts a bank statement bundle in status new. */
    public static BankStatementBundle newBankStatementBundle(String code, String label) {
        return new BankStatementBundle(code, label, 0.0, false, 0.0, "", BankStatementBundleStatus.NEW);
    }
}
