package com.acme.finance.regreport.submission.draft;

import java.util.List;

/** A rule a manual submission record must pass. Check returns its problems, or none. */
public interface ManualSubmissionRecordRule {
    List<String> check(ManualSubmissionRecord item);
}
