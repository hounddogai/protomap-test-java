package com.acme.finance.spendctl.spendlimit.exception;

/** One step of the spend limit audit calculation. */
public interface SpendLimitAuditAdjuster {
    String describe();

    double adjust(SpendLimitAudit item, double value);
}
