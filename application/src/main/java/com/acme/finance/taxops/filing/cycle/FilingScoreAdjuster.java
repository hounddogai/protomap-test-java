package com.acme.finance.taxops.filing.cycle;

/** One step of the filing score calculation. */
public interface FilingScoreAdjuster {
    String describe();

    double adjust(FilingScore item, double value);
}
