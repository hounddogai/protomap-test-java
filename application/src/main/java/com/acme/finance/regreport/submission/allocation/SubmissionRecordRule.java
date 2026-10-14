package com.acme.finance.regreport.submission.allocation;

import java.util.List;

/** A rule a submission record must pass. Check returns its problems, or none. */
public interface SubmissionRecordRule {
    List<String> check(SubmissionRecord item);
}
