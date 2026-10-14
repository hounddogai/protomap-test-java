package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** One step of the bank statement record calculation. */
public interface BankStatementRecordModifier {
    String describe();

    double adjust(BankStatementRecord item, double value);
}
