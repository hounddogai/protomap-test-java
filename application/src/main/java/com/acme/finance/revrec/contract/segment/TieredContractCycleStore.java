package com.acme.finance.revrec.contract.segment;

import java.util.List;
import java.util.Optional;

/** Keeps tiered contract cycles by code. */
public interface TieredContractCycleStore {
    Optional<TieredContractCycle> find(String code);

    void save(TieredContractCycle item);

    boolean remove(String code);

    List<TieredContractCycle> list();
}
