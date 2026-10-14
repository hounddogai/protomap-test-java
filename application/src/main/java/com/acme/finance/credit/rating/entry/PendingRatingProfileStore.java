package com.acme.finance.credit.rating.entry;

import java.util.List;
import java.util.Optional;

/** Keeps pending rating profiles by code. */
public interface PendingRatingProfileStore {
    Optional<PendingRatingProfile> find(String code);

    void save(PendingRatingProfile item);

    boolean remove(String code);

    List<PendingRatingProfile> list();
}
