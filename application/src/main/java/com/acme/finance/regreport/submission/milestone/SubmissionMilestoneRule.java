package com.acme.finance.regreport.submission.milestone;

import java.util.List;

/** A rule a submission milestone must pass. Check returns its problems, or none. */
public interface SubmissionMilestoneRule {
    List<String> check(SubmissionMilestone item);
}
