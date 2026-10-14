package com.acme.finance.regreport.submission.draft;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive submission drafts by code. */
public interface AdaptiveSubmissionDraftStore {
    Optional<AdaptiveSubmissionDraft> find(String code);

    void save(AdaptiveSubmissionDraft item);

    boolean remove(String code);

    List<AdaptiveSubmissionDraft> list();
}
