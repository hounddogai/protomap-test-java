package com.acme.finance.cashmgmt.bankstatement.batch;

public final class BankStatementBatches {
    private BankStatementBatches() {}

    /** Starts a bank statement batch in status created. */
    public static BankStatementBatch newBankStatementBatch(String code, String label) {
        return new BankStatementBatch(code, label, "", "", 0.0, false, false, 0.0, BankStatementBatchStatus.CREATED);
    }
}
