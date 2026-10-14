package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** One step of the legacy bank statement rule calculation. */
public interface LegacyBankStatementRuleAdjuster {
    String describe();

    double adjust(LegacyBankStatementRule item, double value);
}
