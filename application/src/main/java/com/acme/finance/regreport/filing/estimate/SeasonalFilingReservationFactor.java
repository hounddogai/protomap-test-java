package com.acme.finance.regreport.filing.estimate;

/** One step of the seasonal filing reservation calculation. */
public interface SeasonalFilingReservationFactor {
    String describe();

    double adjust(SeasonalFilingReservation item, double value);
}
