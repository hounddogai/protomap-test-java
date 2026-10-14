package com.acme.finance.leasing.amortization.variance;

import java.util.List;
import java.util.Optional;

/** Keeps amortization variances by code. */
public interface AmortizationVarianceStore {
    Optional<AmortizationVariance> find(String code);

    void save(AmortizationVariance item);

    boolean remove(String code);

    List<AmortizationVariance> list();
}
