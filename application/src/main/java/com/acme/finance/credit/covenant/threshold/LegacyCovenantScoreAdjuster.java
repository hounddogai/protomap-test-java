package com.acme.finance.credit.covenant.threshold;

/** One step of the legacy covenant score calculation. */
public interface LegacyCovenantScoreAdjuster {
    String describe();

    double adjust(LegacyCovenantScore item, double value);
}
