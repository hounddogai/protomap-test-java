package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit overrides by code. */
public interface SpendLimitOverrideStore {
    Optional<SpendLimitOverride> find(String code);

    void save(SpendLimitOverride item);

    boolean remove(String code);

    List<SpendLimitOverride> list();
}
