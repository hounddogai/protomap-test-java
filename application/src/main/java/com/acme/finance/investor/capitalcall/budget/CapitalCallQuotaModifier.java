package com.acme.finance.investor.capitalcall.budget;

/** One step of the capital call quota calculation. */
public interface CapitalCallQuotaModifier {
    String describe();

    double adjust(CapitalCallQuota item, double value);
}
