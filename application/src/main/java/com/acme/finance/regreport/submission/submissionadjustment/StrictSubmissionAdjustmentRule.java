package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;

/** A rule a strict submission adjustment must pass. Check returns its problems, or none. */
public interface StrictSubmissionAdjustmentRule {
    List<String> check(StrictSubmissionAdjustment item);
}
