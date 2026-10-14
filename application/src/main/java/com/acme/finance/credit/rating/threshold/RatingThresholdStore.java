package com.acme.finance.credit.rating.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps rating thresholds by code. */
public interface RatingThresholdStore {
    Optional<RatingThreshold> find(String code);

    void save(RatingThreshold item);

    boolean remove(String code);

    List<RatingThreshold> list();
}
