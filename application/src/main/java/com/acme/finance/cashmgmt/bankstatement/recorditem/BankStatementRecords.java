package com.acme.finance.cashmgmt.bankstatement.recorditem;

public final class BankStatementRecords {
    private BankStatementRecords() {}

    /** Starts a bank statement record in status new. */
    public static BankStatementRecord newBankStatementRecord(String code, String name) {
        return new BankStatementRecord(code, name, 0, 0, 0.0, BankStatementRecordStatus.NEW);
    }
}
