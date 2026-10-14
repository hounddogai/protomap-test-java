package com.acme.finance.regreport.submission.adjustment;

import java.util.List;

/** A rule a submission plan must pass. Check returns its problems, or none. */
public interface SubmissionPlanRule {
    List<String> check(SubmissionPlan item);
}
