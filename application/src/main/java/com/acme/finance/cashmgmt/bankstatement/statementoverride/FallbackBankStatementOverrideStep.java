package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** One step of the fallback bank statement override calculation. */
public interface FallbackBankStatementOverrideStep {
    String describe();

    double adjust(FallbackBankStatementOverride item, double value);
}
