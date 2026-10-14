package com.acme.finance.regreport.statutoryreturn.variance;

/** One step of the manual statutory return score calculation. */
public interface ManualStatutoryReturnScoreModifier {
    String describe();

    double adjust(ManualStatutoryReturnScore item, double value);
}
