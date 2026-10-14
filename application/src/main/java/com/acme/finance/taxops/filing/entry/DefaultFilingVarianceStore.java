package com.acme.finance.taxops.filing.entry;

import java.util.List;
import java.util.Optional;

/** Keeps default filing variances by code. */
public interface DefaultFilingVarianceStore {
    Optional<DefaultFilingVariance> find(String code);

    void save(DefaultFilingVariance item);

    boolean remove(String code);

    List<DefaultFilingVariance> list();
}
