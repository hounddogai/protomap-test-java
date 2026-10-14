package com.acme.finance.revrec.contract.variance;

import java.util.List;
import java.util.Optional;

/** Keeps contract tiers by code. */
public interface ContractTierStore {
    Optional<ContractTier> find(String code);

    void save(ContractTier item);

    boolean remove(String code);

    List<ContractTier> list();
}
