package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback spend limit bundles by code. */
public interface FallbackSpendLimitBundleStore {
    Optional<FallbackSpendLimitBundle> find(String code);

    void save(FallbackSpendLimitBundle item);

    boolean remove(String code);

    List<FallbackSpendLimitBundle> list();
}
