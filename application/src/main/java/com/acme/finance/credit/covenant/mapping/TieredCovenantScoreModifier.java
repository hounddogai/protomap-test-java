package com.acme.finance.credit.covenant.mapping;

/** One step of the tiered covenant score calculation. */
public interface TieredCovenantScoreModifier {
    String describe();

    double adjust(TieredCovenantScore item, double value);
}
