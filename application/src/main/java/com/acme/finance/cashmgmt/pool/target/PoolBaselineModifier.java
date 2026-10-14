package com.acme.finance.cashmgmt.pool.target;

/** One step of the pool baseline calculation. */
public interface PoolBaselineModifier {
    String describe();

    double adjust(PoolBaseline item, double value);
}
