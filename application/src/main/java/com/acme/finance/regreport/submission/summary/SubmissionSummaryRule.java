package com.acme.finance.regreport.submission.summary;

import java.util.List;

/** A rule a submission summary must pass. Check returns its problems, or none. */
public interface SubmissionSummaryRule {
    List<String> check(SubmissionSummary item);
}
