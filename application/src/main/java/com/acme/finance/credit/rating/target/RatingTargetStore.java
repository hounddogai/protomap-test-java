package com.acme.finance.credit.rating.target;

import java.util.List;
import java.util.Optional;

/** Keeps rating targets by code. */
public interface RatingTargetStore {
    Optional<RatingTarget> find(String code);

    void save(RatingTarget item);

    boolean remove(String code);

    List<RatingTarget> list();
}
