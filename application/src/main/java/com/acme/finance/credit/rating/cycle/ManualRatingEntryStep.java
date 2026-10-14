package com.acme.finance.credit.rating.cycle;

/** One step of the manual rating entry calculation. */
public interface ManualRatingEntryStep {
    String describe();

    double adjust(ManualRatingEntry item, double value);
}
