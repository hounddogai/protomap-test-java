package com.acme.finance.fpna.driver.variance;

import java.util.List;
import java.util.Optional;

/** Keeps capped driver variances by code. */
public interface CappedDriverVarianceStore {
    Optional<CappedDriverVariance> find(String code);

    void save(CappedDriverVariance item);

    boolean remove(String code);

    List<CappedDriverVariance> list();
}
