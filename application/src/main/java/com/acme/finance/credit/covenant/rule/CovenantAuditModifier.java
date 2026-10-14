package com.acme.finance.credit.covenant.rule;

/** One step of the covenant audit calculation. */
public interface CovenantAuditModifier {
    String describe();

    double adjust(CovenantAudit item, double value);
}
