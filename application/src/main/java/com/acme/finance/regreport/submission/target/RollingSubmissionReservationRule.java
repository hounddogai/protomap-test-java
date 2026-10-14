package com.acme.finance.regreport.submission.target;

import java.util.List;

/** A rule a rolling submission reservation must pass. Check returns its problems, or none. */
public interface RollingSubmissionReservationRule {
    List<String> check(RollingSubmissionReservation item);
}
