package com.acme.finance.cashmgmt.bankstatement.draft;

public final class BankStatementNotices {
    private BankStatementNotices() {}

    /** Starts a bank statement notice in status created. */
    public static BankStatementNotice newBankStatementNotice(String code, String title) {
        return new BankStatementNotice(code, title, 0.0, 0, "", false, BankStatementNoticeStatus.CREATED);
    }
}
