package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit targets by code. */
public interface SpendLimitTargetStore {
    Optional<SpendLimitTarget> find(String code);

    void save(SpendLimitTarget item);

    boolean remove(String code);

    List<SpendLimitTarget> list();
}
