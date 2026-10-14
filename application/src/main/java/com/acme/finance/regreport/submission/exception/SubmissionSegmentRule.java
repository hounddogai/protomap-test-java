package com.acme.finance.regreport.submission.exception;

import java.util.List;

/** A rule a submission segment must pass. Check returns its problems, or none. */
public interface SubmissionSegmentRule {
    List<String> check(SubmissionSegment item);
}
