package com.acme.finance.closeops.elimination.variance;

/** One step of the global elimination score calculation. */
public interface GlobalEliminationScoreFactor {
    String describe();

    double adjust(GlobalEliminationScore item, double value);
}
