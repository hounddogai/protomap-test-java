package com.acme.finance.cashmgmt.bankstatement.batch;

/** One step of the lenient bank statement profile calculation. */
public interface LenientBankStatementProfileAdjuster {
    String describe();

    double adjust(LenientBankStatementProfile item, double value);
}
