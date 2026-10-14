package com.acme.finance.cashmgmt.bankstatement.manifest;

/** One step of the regional bank statement entry calculation. */
public interface RegionalBankStatementEntryModifier {
    String describe();

    double adjust(RegionalBankStatementEntry item, double value);
}
