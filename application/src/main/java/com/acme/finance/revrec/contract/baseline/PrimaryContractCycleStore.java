package com.acme.finance.revrec.contract.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps primary contract cycles by code. */
public interface PrimaryContractCycleStore {
    Optional<PrimaryContractCycle> find(String code);

    void save(PrimaryContractCycle item);

    boolean remove(String code);

    List<PrimaryContractCycle> list();
}
