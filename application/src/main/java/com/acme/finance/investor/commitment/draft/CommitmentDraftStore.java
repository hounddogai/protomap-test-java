package com.acme.finance.investor.commitment.draft;

import java.util.List;
import java.util.Optional;

/** Keeps commitment drafts by code. */
public interface CommitmentDraftStore {
    Optional<CommitmentDraft> find(String code);

    void save(CommitmentDraft item);

    boolean remove(String code);

    List<CommitmentDraft> list();
}
