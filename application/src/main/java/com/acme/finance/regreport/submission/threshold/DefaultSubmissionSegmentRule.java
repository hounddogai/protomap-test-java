package com.acme.finance.regreport.submission.threshold;

import java.util.List;

/** A rule a default submission segment must pass. Check returns its problems, or none. */
public interface DefaultSubmissionSegmentRule {
    List<String> check(DefaultSubmissionSegment item);
}
