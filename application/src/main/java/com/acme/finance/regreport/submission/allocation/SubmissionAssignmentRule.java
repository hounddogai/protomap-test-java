package com.acme.finance.regreport.submission.allocation;

import java.util.List;

/** A rule a submission assignment must pass. Check returns its problems, or none. */
public interface SubmissionAssignmentRule {
    List<String> check(SubmissionAssignment item);
}
