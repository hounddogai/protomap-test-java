package com.acme.finance.regreport.submission.request;

import java.util.List;

/** A rule a fallback submission batch must pass. Check returns its problems, or none. */
public interface FallbackSubmissionBatchRule {
    List<String> check(FallbackSubmissionBatch item);
}
