package com.acme.finance.cashmgmt.bankstatement.digest;

/** One step of the bank statement slot calculation. */
public interface BankStatementSlotFactor {
    String describe();

    double adjust(BankStatementSlot item, double value);
}
