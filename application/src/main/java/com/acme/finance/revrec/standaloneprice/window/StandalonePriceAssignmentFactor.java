package com.acme.finance.revrec.standaloneprice.window;

/** One step of the standalone price assignment calculation. */
public interface StandalonePriceAssignmentFactor {
    String describe();

    double adjust(StandalonePriceAssignment item, double value);
}
