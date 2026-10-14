package com.acme.finance.credit.rating.entry;

import java.util.List;
import java.util.Optional;

/** Keeps rating entries by code. */
public interface RatingEntryStore {
    Optional<RatingEntry> find(String code);

    void save(RatingEntry item);

    boolean remove(String code);

    List<RatingEntry> list();
}
