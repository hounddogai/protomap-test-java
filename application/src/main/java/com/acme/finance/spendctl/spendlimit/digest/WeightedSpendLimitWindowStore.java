package com.acme.finance.spendctl.spendlimit.digest;

import java.util.List;
import java.util.Optional;

/** Keeps weighted spend limit windows by code. */
public interface WeightedSpendLimitWindowStore {
    Optional<WeightedSpendLimitWindow> find(String code);

    void save(WeightedSpendLimitWindow item);

    boolean remove(String code);

    List<WeightedSpendLimitWindow> list();
}
