package com.acme.finance.regreport.statutoryreturn.draft;

/** One step of the statutory return score calculation. */
public interface StatutoryReturnScoreModifier {
    String describe();

    double adjust(StatutoryReturnScore item, double value);
}
