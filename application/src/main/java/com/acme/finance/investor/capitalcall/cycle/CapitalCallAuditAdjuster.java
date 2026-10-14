package com.acme.finance.investor.capitalcall.cycle;

/** One step of the capital call audit calculation. */
public interface CapitalCallAuditAdjuster {
    String describe();

    double adjust(CapitalCallAudit item, double value);
}
