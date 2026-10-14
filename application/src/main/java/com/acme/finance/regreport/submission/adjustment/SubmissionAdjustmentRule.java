package com.acme.finance.regreport.submission.adjustment;

import java.util.List;

/** A rule a submission adjustment must pass. Check returns its problems, or none. */
public interface SubmissionAdjustmentRule {
    List<String> check(SubmissionAdjustment item);
}
