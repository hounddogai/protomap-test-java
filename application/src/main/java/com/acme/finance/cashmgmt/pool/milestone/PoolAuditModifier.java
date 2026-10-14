package com.acme.finance.cashmgmt.pool.milestone;

/** One step of the pool audit calculation. */
public interface PoolAuditModifier {
    String describe();

    double adjust(PoolAudit item, double value);
}
