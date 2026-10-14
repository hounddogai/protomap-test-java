package com.acme.finance.cashmgmt.bankstatement.digest;

public final class BankStatementSlots {
    private BankStatementSlots() {}

    /** Starts a bank statement slot in status new. */
    public static BankStatementSlot newBankStatementSlot(String code, String title) {
        return new BankStatementSlot(code, title, "", 0, 0, 0.0, 0, "", false, BankStatementSlotStatus.NEW);
    }
}
