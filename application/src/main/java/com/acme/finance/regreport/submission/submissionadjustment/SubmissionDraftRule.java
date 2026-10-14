package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;

/** A rule a submission draft must pass. Check returns its problems, or none. */
public interface SubmissionDraftRule {
    List<String> check(SubmissionDraft item);
}
