package com.acme.finance.revrec.contract.variance;

import java.util.List;
import java.util.Optional;

/** Keeps contract variances by code. */
public interface ContractVarianceStore {
    Optional<ContractVariance> find(String code);

    void save(ContractVariance item);

    boolean remove(String code);

    List<ContractVariance> list();
}
