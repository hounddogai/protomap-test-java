package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps capped statutory return variances by code. */
public interface CappedStatutoryReturnVarianceStore {
    Optional<CappedStatutoryReturnVariance> find(String code);

    void save(CappedStatutoryReturnVariance item);

    boolean remove(String code);

    List<CappedStatutoryReturnVariance> list();
}
