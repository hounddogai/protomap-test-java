package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;
import java.util.Optional;

/** Keeps contract metrics by code. */
public interface ContractMetricStore {
    Optional<ContractMetric> find(String code);

    void save(ContractMetric item);

    boolean remove(String code);

    List<ContractMetric> list();
}
