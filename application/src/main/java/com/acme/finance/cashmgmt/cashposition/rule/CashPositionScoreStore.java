package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Optional;

/** Keeps cash position scores by code. */
public interface CashPositionScoreStore {
    Optional<CashPositionScore> find(String code);

    void save(CashPositionScore item);

    boolean remove(String code);

    List<CashPositionScore> list();
}
