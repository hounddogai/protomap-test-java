package com.acme.finance.revrec.contract.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps contract overrides by code. */
public interface ContractOverrideStore {
    Optional<ContractOverride> find(String code);

    void save(ContractOverride item);

    boolean remove(String code);

    List<ContractOverride> list();
}
