package com.acme.finance.regreport.submission.draft;

import java.util.List;

/** A rule a adaptive submission draft must pass. Check returns its problems, or none. */
public interface AdaptiveSubmissionDraftRule {
    List<String> check(AdaptiveSubmissionDraft item);
}
