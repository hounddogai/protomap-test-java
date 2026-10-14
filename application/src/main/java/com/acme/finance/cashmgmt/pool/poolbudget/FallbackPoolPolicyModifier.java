package com.acme.finance.cashmgmt.pool.poolbudget;

/** One step of the fallback pool policy calculation. */
public interface FallbackPoolPolicyModifier {
    String describe();

    double adjust(FallbackPoolPolicy item, double value);
}
