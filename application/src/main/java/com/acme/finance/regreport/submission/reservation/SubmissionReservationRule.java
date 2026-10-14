package com.acme.finance.regreport.submission.reservation;

import java.util.List;

/** A rule a submission reservation must pass. Check returns its problems, or none. */
public interface SubmissionReservationRule {
    List<String> check(SubmissionReservation item);
}
