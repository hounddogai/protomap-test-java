package com.acme.finance.regreport.submission.target;

/** One step of the rolling submission reservation calculation. */
public interface RollingSubmissionReservationStep {
    String describe();

    double adjust(RollingSubmissionReservation item, double value);
}
