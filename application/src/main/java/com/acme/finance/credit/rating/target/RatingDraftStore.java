package com.acme.finance.credit.rating.target;

import java.util.List;
import java.util.Optional;

/** Keeps rating drafts by code. */
public interface RatingDraftStore {
    Optional<RatingDraft> find(String code);

    void save(RatingDraft item);

    boolean remove(String code);

    List<RatingDraft> list();
}
