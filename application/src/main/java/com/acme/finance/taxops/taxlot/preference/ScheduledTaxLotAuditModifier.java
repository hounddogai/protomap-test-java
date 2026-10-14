package com.acme.finance.taxops.taxlot.preference;

/** One step of the scheduled tax lot audit calculation. */
public interface ScheduledTaxLotAuditModifier {
    String describe();

    double adjust(ScheduledTaxLotAudit item, double value);
}
