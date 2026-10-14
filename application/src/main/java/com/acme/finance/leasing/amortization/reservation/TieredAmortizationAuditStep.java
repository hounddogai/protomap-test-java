package com.acme.finance.leasing.amortization.reservation;

/** One step of the tiered amortization audit calculation. */
public interface TieredAmortizationAuditStep {
    String describe();

    double adjust(TieredAmortizationAudit item, double value);
}
