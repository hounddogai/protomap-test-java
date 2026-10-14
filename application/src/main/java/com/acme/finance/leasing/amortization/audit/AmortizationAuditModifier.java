package com.acme.finance.leasing.amortization.audit;

/** One step of the amortization audit calculation. */
public interface AmortizationAuditModifier {
    String describe();

    double adjust(AmortizationAudit item, double value);
}
