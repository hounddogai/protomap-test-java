package com.acme.finance.regreport.submission.allocation;

import java.util.List;

/** A rule a submission allocation must pass. Check returns its problems, or none. */
public interface SubmissionAllocationRule {
    List<String> check(SubmissionAllocation item);
}
