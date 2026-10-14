package com.acme.finance.credit.rating.rule;

import java.util.List;
import java.util.Optional;

/** Keeps rating bundles by code. */
public interface RatingBundleStore {
    Optional<RatingBundle> find(String code);

    void save(RatingBundle item);

    boolean remove(String code);

    List<RatingBundle> list();
}
