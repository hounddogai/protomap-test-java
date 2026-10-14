package com.acme.finance.regreport.submission.target;

import java.util.List;

/** A rule a submission target must pass. Check returns its problems, or none. */
public interface SubmissionTargetRule {
    List<String> check(SubmissionTarget item);
}
