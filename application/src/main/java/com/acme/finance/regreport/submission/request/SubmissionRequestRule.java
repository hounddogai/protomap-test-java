package com.acme.finance.regreport.submission.request;

import java.util.List;

/** A rule a submission request must pass. Check returns its problems, or none. */
public interface SubmissionRequestRule {
    List<String> check(SubmissionRequest item);
}
