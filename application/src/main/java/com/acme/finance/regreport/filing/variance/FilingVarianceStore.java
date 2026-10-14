package com.acme.finance.regreport.filing.variance;

import java.util.List;
import java.util.Optional;

/** Keeps filing variances by code. */
public interface FilingVarianceStore {
    Optional<FilingVariance> find(String code);

    void save(FilingVariance item);

    boolean remove(String code);

    List<FilingVariance> list();
}
