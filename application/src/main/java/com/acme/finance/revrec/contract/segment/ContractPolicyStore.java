package com.acme.finance.revrec.contract.segment;

import java.util.List;
import java.util.Optional;

/** Keeps contract policies by code. */
public interface ContractPolicyStore {
    Optional<ContractPolicy> find(String code);

    void save(ContractPolicy item);

    boolean remove(String code);

    List<ContractPolicy> list();
}
