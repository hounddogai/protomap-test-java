package com.acme.finance.credit.rating.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps rating assignments by code. */
public interface RatingAssignmentStore {
    Optional<RatingAssignment> find(String code);

    void save(RatingAssignment item);

    boolean remove(String code);

    List<RatingAssignment> list();
}
