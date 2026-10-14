package com.acme.finance.cashmgmt.bankstatement.manifest;

/** One step of the manual bank statement rollup calculation. */
public interface ManualBankStatementRollupModifier {
    String describe();

    double adjust(ManualBankStatementRollup item, double value);
}
