package com.acme.finance.revrec.contract.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps contract cycles by code. */
public interface ContractCycleStore {
    Optional<ContractCycle> find(String code);

    void save(ContractCycle item);

    boolean remove(String code);

    List<ContractCycle> list();
}
