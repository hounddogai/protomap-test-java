package com.acme.finance.regreport.statutoryreturn.variance;

/** One step of the pending statutory return score calculation. */
public interface PendingStatutoryReturnScoreAdjuster {
    String describe();

    double adjust(PendingStatutoryReturnScore item, double value);
}
