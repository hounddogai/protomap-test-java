package com.acme.finance.credit.covenant.recorditem;

/** One step of the legacy covenant record calculation. */
public interface LegacyCovenantRecordAdjuster {
    String describe();

    double adjust(LegacyCovenantRecord item, double value);
}
