package com.acme.finance.cashmgmt.bankstatement.agreement;

public final class BankStatementSchedules {
    private BankStatementSchedules() {}

    /** Starts a bank statement schedule in status requested. */
    public static BankStatementSchedule newBankStatementSchedule(String code, String name) {
        return new BankStatementSchedule(code, name, 0.0, "", "", 0, 0, BankStatementScheduleStatus.REQUESTED);
    }
}
