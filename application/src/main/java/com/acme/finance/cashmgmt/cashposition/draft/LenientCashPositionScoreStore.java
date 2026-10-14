package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient cash position scores by code. */
public interface LenientCashPositionScoreStore {
    Optional<LenientCashPositionScore> find(String code);

    void save(LenientCashPositionScore item);

    boolean remove(String code);

    List<LenientCashPositionScore> list();
}
