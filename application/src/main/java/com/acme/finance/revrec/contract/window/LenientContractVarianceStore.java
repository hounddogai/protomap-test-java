package com.acme.finance.revrec.contract.window;

import java.util.List;
import java.util.Optional;

/** Keeps lenient contract variances by code. */
public interface LenientContractVarianceStore {
    Optional<LenientContractVariance> find(String code);

    void save(LenientContractVariance item);

    boolean remove(String code);

    List<LenientContractVariance> list();
}
