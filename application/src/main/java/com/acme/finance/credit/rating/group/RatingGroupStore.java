package com.acme.finance.credit.rating.group;

import java.util.List;
import java.util.Optional;

/** Keeps rating groups by code. */
public interface RatingGroupStore {
    Optional<RatingGroup> find(String code);

    void save(RatingGroup item);

    boolean remove(String code);

    List<RatingGroup> list();
}
