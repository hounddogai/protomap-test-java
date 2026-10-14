package com.acme.finance.leasing.renewal.tier;

import java.util.List;
import java.util.Optional;

/** Keeps renewal variances by code. */
public interface RenewalVarianceStore {
    Optional<RenewalVariance> find(String code);

    void save(RenewalVariance item);

    boolean remove(String code);

    List<RenewalVariance> list();
}
