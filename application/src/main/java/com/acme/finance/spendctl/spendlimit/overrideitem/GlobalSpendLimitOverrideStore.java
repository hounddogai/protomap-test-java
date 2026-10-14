package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps global spend limit overrides by code. */
public interface GlobalSpendLimitOverrideStore {
    Optional<GlobalSpendLimitOverride> find(String code);

    void save(GlobalSpendLimitOverride item);

    boolean remove(String code);

    List<GlobalSpendLimitOverride> list();
}
