package com.acme.finance.cashmgmt.bankstatement.agreement;

/** One step of the bank statement schedule calculation. */
public interface BankStatementScheduleModifier {
    String describe();

    double adjust(BankStatementSchedule item, double value);
}
