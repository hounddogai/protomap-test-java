package com.acme.finance.spendctl.spendlimit.profile;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit profiles by code. */
public interface SpendLimitProfileStore {
    Optional<SpendLimitProfile> find(String code);

    void save(SpendLimitProfile item);

    boolean remove(String code);

    List<SpendLimitProfile> list();
}
