package com.acme.finance.credit.covenant.audit;

/** One step of the scheduled covenant audit calculation. */
public interface ScheduledCovenantAuditModifier {
    String describe();

    double adjust(ScheduledCovenantAudit item, double value);
}
