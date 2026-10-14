package com.acme.finance.leasing.renewal.variance;

import java.util.List;
import java.util.Optional;

/** Keeps lenient renewal variances by code. */
public interface LenientRenewalVarianceStore {
    Optional<LenientRenewalVariance> find(String code);

    void save(LenientRenewalVariance item);

    boolean remove(String code);

    List<LenientRenewalVariance> list();
}
