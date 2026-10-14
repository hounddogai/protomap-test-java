package com.acme.finance.credit.exposure.bundle;

/** One step of the seasonal exposure reservation calculation. */
public interface SeasonalExposureReservationAdjuster {
    String describe();

    double adjust(SeasonalExposureReservation item, double value);
}
