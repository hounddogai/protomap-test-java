package com.acme.finance.taxops.taxreturn.preference;

/** One step of the tax return score calculation. */
public interface TaxReturnScoreStep {
    String describe();

    double adjust(TaxReturnScore item, double value);
}
