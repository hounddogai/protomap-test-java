package com.acme.finance.cashmgmt.pool.audit;

/** One step of the rolling pool audit calculation. */
public interface RollingPoolAuditAdjuster {
    String describe();

    double adjust(RollingPoolAudit item, double value);
}
