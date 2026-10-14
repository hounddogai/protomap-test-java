package com.acme.finance.cashmgmt.bankstatement.draft;

public final class BankStatementAgreements {
    private BankStatementAgreements() {}

    /** Starts a bank statement agreement in status draft. */
    public static BankStatementAgreement newBankStatementAgreement(String code, String name) {
        return new BankStatementAgreement(
                code,
                name,
                0,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                0,
                0,
                BankStatementAgreementStatus.DRAFT);
    }
}
