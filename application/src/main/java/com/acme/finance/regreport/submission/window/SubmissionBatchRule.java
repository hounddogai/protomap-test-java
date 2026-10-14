package com.acme.finance.regreport.submission.window;

import java.util.List;

/** A rule a submission batch must pass. Check returns its problems, or none. */
public interface SubmissionBatchRule {
    List<String> check(SubmissionBatch item);
}
