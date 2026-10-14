package com.acme.finance.credit.rating.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rating preferences by code. */
public interface RatingPreferenceStore {
    Optional<RatingPreference> find(String code);

    void save(RatingPreference item);

    boolean remove(String code);

    List<RatingPreference> list();
}
