package com.acme.finance.regreport.submission.digest;

import java.util.List;

/** A rule a submission digest must pass. Check returns its problems, or none. */
public interface SubmissionDigestRule {
    List<String> check(SubmissionDigest item);
}
