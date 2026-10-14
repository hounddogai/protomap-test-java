package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return variances by code. */
public interface StatutoryReturnVarianceStore {
    Optional<StatutoryReturnVariance> find(String code);

    void save(StatutoryReturnVariance item);

    boolean remove(String code);

    List<StatutoryReturnVariance> list();
}
