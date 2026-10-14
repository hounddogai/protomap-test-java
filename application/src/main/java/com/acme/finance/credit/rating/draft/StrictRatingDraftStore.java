package com.acme.finance.credit.rating.draft;

import java.util.List;
import java.util.Optional;

/** Keeps strict rating drafts by code. */
public interface StrictRatingDraftStore {
    Optional<StrictRatingDraft> find(String code);

    void save(StrictRatingDraft item);

    boolean remove(String code);

    List<StrictRatingDraft> list();
}
