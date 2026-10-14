package com.acme.finance.regreport.submission.reservation;

import java.util.List;

/** A rule a submission group must pass. Check returns its problems, or none. */
public interface SubmissionGroupRule {
    List<String> check(SubmissionGroup item);
}
