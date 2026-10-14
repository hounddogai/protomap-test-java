package com.acme.finance.revrec.contract.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps contract bundles by code. */
public interface ContractBundleStore {
    Optional<ContractBundle> find(String code);

    void save(ContractBundle item);

    boolean remove(String code);

    List<ContractBundle> list();
}
