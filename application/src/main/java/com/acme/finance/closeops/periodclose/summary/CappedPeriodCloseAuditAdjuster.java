package com.acme.finance.closeops.periodclose.summary;

/** One step of the capped period close audit calculation. */
public interface CappedPeriodCloseAuditAdjuster {
    String describe();

    double adjust(CappedPeriodCloseAudit item, double value);
}
