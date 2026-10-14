package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;
import java.util.Optional;

/** Keeps default spend limit requests by code. */
public interface DefaultSpendLimitRequestStore {
    Optional<DefaultSpendLimitRequest> find(String code);

    void save(DefaultSpendLimitRequest item);

    boolean remove(String code);

    List<DefaultSpendLimitRequest> list();
}
