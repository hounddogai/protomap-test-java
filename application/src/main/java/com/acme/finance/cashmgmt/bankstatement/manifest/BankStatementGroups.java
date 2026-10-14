package com.acme.finance.cashmgmt.bankstatement.manifest;

public final class BankStatementGroups {
    private BankStatementGroups() {}

    /** Starts a bank statement group in status new. */
    public static BankStatementGroup newBankStatementGroup(String code, String label) {
        return new BankStatementGroup(code, label, "", false, 0.0, 0, 0.0, BankStatementGroupStatus.NEW);
    }
}
