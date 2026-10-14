package com.acme.finance.credit.exposure.bundle;

import java.util.List;

/** A rule a seasonal exposure reservation must pass. Check returns its problems, or none. */
public interface SeasonalExposureReservationRule {
    List<String> check(SeasonalExposureReservation item);
}
