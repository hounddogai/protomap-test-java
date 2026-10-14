package com.acme.finance.revrec.contract.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps contract rollups by code. */
public interface ContractRollupStore {
    Optional<ContractRollup> find(String code);

    void save(ContractRollup item);

    boolean remove(String code);

    List<ContractRollup> list();
}
