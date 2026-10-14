package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission drafts by code. */
public interface SubmissionDraftStore {
    Optional<SubmissionDraft> find(String code);

    void save(SubmissionDraft item);

    boolean remove(String code);

    List<SubmissionDraft> list();
}
