package com.acme.finance.cashmgmt.bankstatement.entry;

/** One step of the pending bank statement entry calculation. */
public interface PendingBankStatementEntryModifier {
    String describe();

    double adjust(PendingBankStatementEntry item, double value);
}
