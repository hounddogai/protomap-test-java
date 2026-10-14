package com.acme.finance.regreport.submission.window;

import java.util.List;

/** A rule a submission exception must pass. Check returns its problems, or none. */
public interface SubmissionExceptionRule {
    List<String> check(SubmissionException item);
}
