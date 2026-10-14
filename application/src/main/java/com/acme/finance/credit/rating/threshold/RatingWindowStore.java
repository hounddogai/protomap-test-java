package com.acme.finance.credit.rating.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps rating windows by code. */
public interface RatingWindowStore {
    Optional<RatingWindow> find(String code);

    void save(RatingWindow item);

    boolean remove(String code);

    List<RatingWindow> list();
}
