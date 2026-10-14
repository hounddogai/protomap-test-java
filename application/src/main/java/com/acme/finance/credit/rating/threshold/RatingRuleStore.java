package com.acme.finance.credit.rating.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps rating rules by code. */
public interface RatingRuleStore {
    Optional<RatingRule> find(String code);

    void save(RatingRule item);

    boolean remove(String code);

    List<RatingRule> list();
}
