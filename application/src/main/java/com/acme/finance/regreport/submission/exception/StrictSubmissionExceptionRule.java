package com.acme.finance.regreport.submission.exception;

import java.util.List;

/** A rule a strict submission exception must pass. Check returns its problems, or none. */
public interface StrictSubmissionExceptionRule {
    List<String> check(StrictSubmissionException item);
}
