package com.acme.finance.closeops.periodclose.variance;

/** One step of the tiered period close audit calculation. */
public interface TieredPeriodCloseAuditFactor {
    String describe();

    double adjust(TieredPeriodCloseAudit item, double value);
}
