package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit bundles by code. */
public interface SpendLimitBundleStore {
    Optional<SpendLimitBundle> find(String code);

    void save(SpendLimitBundle item);

    boolean remove(String code);

    List<SpendLimitBundle> list();
}
