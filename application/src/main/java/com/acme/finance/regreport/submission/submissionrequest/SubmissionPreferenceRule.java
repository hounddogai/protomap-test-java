package com.acme.finance.regreport.submission.submissionrequest;

import java.util.List;

/** A rule a submission preference must pass. Check returns its problems, or none. */
public interface SubmissionPreferenceRule {
    List<String> check(SubmissionPreference item);
}
