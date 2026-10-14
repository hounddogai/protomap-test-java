package com.acme.finance.taxops.taxlot.variance;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot variances by code. */
public interface TaxLotVarianceStore {
    Optional<TaxLotVariance> find(String code);

    void save(TaxLotVariance item);

    boolean remove(String code);

    List<TaxLotVariance> list();
}
