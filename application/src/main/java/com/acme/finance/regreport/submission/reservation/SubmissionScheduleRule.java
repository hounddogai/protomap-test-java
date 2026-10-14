package com.acme.finance.regreport.submission.reservation;

import java.util.List;

/** A rule a submission schedule must pass. Check returns its problems, or none. */
public interface SubmissionScheduleRule {
    List<String> check(SubmissionSchedule item);
}
