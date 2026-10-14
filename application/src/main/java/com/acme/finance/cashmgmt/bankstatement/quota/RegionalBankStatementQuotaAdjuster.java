package com.acme.finance.cashmgmt.bankstatement.quota;

/** One step of the regional bank statement quota calculation. */
public interface RegionalBankStatementQuotaAdjuster {
    String describe();

    double adjust(RegionalBankStatementQuota item, double value);
}
