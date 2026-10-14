package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** One step of the adaptive bank statement quota calculation. */
public interface AdaptiveBankStatementQuotaModifier {
    String describe();

    double adjust(AdaptiveBankStatementQuota item, double value);
}
