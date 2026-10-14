package com.acme.finance.regreport.submission.profile;

import java.util.List;

/** A rule a submission profile must pass. Check returns its problems, or none. */
public interface SubmissionProfileRule {
    List<String> check(SubmissionProfile item);
}
