package com.acme.finance.revrec.contract.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps contract scores by code. */
public interface ContractScoreStore {
    Optional<ContractScore> find(String code);

    void save(ContractScore item);

    boolean remove(String code);

    List<ContractScore> list();
}
