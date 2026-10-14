package com.acme.finance.credit.rating.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive rating assignments by code. */
public interface AdaptiveRatingAssignmentStore {
    Optional<AdaptiveRatingAssignment> find(String code);

    void save(AdaptiveRatingAssignment item);

    boolean remove(String code);

    List<AdaptiveRatingAssignment> list();
}
