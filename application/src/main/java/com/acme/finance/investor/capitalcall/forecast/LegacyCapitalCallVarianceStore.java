package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps legacy capital call variances by code. */
public interface LegacyCapitalCallVarianceStore {
    Optional<LegacyCapitalCallVariance> find(String code);

    void save(LegacyCapitalCallVariance item);

    boolean remove(String code);

    List<LegacyCapitalCallVariance> list();
}
