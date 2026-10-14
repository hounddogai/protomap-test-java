package com.acme.finance.cashmgmt.bankstatement.audit;

/** One step of the manual bank statement group calculation. */
public interface ManualBankStatementGroupAdjuster {
    String describe();

    double adjust(ManualBankStatementGroup item, double value);
}
