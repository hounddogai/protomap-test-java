package com.acme.finance.credit.rating.rule;

import java.util.List;
import java.util.Optional;

/** Keeps lenient rating rules by code. */
public interface LenientRatingRuleStore {
    Optional<LenientRatingRule> find(String code);

    void save(LenientRatingRule item);

    boolean remove(String code);

    List<LenientRatingRule> list();
}
