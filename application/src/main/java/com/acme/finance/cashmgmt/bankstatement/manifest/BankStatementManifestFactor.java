package com.acme.finance.cashmgmt.bankstatement.manifest;

/** One step of the bank statement manifest calculation. */
public interface BankStatementManifestFactor {
    String describe();

    double adjust(BankStatementManifest item, double value);
}
