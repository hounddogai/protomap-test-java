package com.acme.finance.cashmgmt.bankstatement.agreement;

/** One step of the scheduled bank statement agreement calculation. */
public interface ScheduledBankStatementAgreementModifier {
    String describe();

    double adjust(ScheduledBankStatementAgreement item, double value);
}
