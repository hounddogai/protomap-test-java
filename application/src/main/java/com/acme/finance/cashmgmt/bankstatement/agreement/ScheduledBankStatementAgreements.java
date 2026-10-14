package com.acme.finance.cashmgmt.bankstatement.agreement;

public final class ScheduledBankStatementAgreements {
    private ScheduledBankStatementAgreements() {}

    /** Starts a scheduled bank statement agreement in status proposed. */
    public static ScheduledBankStatementAgreement newScheduledBankStatementAgreement(String code, String label) {
        return new ScheduledBankStatementAgreement(
                code,
                label,
                "",
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                "",
                "",
                ScheduledBankStatementAgreementStatus.PROPOSED);
    }
}
