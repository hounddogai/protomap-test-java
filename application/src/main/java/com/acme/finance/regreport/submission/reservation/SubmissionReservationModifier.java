package com.acme.finance.regreport.submission.reservation;

/** One step of the submission reservation calculation. */
public interface SubmissionReservationModifier {
    String describe();

    double adjust(SubmissionReservation item, double value);
}
