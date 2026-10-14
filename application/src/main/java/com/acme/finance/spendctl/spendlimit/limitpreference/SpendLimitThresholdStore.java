package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit thresholds by code. */
public interface SpendLimitThresholdStore {
    Optional<SpendLimitThreshold> find(String code);

    void save(SpendLimitThreshold item);

    boolean remove(String code);

    List<SpendLimitThreshold> list();
}
