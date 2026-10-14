package com.acme.finance.cashmgmt.bankstatement.entry;

public final class BankStatementTemplates {
    private BankStatementTemplates() {}

    /** Starts a bank statement template in status requested. */
    public static BankStatementTemplate newBankStatementTemplate(String code, String name) {
        return new BankStatementTemplate(code, name, "", 0, "", 0.0, 0, 0.0, BankStatementTemplateStatus.REQUESTED);
    }
}
