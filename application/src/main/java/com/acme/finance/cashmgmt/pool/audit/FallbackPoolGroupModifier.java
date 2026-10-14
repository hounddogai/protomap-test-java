package com.acme.finance.cashmgmt.pool.audit;

/** One step of the fallback pool group calculation. */
public interface FallbackPoolGroupModifier {
    String describe();

    double adjust(FallbackPoolGroup item, double value);
}
