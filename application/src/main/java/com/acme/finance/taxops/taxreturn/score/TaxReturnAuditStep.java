package com.acme.finance.taxops.taxreturn.score;

/** One step of the tax return audit calculation. */
public interface TaxReturnAuditStep {
    String describe();

    double adjust(TaxReturnAudit item, double value);
}
