package com.acme.finance.revrec.contract.rule;

import java.util.List;
import java.util.Optional;

/** Keeps contract estimates by code. */
public interface ContractEstimateStore {
    Optional<ContractEstimate> find(String code);

    void save(ContractEstimate item);

    boolean remove(String code);

    List<ContractEstimate> list();
}
