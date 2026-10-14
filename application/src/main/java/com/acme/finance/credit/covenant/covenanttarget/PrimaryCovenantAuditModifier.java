package com.acme.finance.credit.covenant.covenanttarget;

/** One step of the primary covenant audit calculation. */
public interface PrimaryCovenantAuditModifier {
    String describe();

    double adjust(PrimaryCovenantAudit item, double value);
}
