package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit scores by code. */
public interface SpendLimitScoreStore {
    Optional<SpendLimitScore> find(String code);

    void save(SpendLimitScore item);

    boolean remove(String code);

    List<SpendLimitScore> list();
}
