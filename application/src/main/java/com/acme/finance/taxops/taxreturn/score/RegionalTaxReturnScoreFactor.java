package com.acme.finance.taxops.taxreturn.score;

/** One step of the regional tax return score calculation. */
public interface RegionalTaxReturnScoreFactor {
    String describe();

    double adjust(RegionalTaxReturnScore item, double value);
}
