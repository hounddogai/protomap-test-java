package com.acme.finance.spendctl.spendlimit.profile;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit requests by code. */
public interface SpendLimitRequestStore {
    Optional<SpendLimitRequest> find(String code);

    void save(SpendLimitRequest item);

    boolean remove(String code);

    List<SpendLimitRequest> list();
}
