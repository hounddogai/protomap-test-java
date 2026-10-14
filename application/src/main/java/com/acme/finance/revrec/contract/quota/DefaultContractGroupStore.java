package com.acme.finance.revrec.contract.quota;

import java.util.List;
import java.util.Optional;

/** Keeps default contract groups by code. */
public interface DefaultContractGroupStore {
    Optional<DefaultContractGroup> find(String code);

    void save(DefaultContractGroup item);

    boolean remove(String code);

    List<DefaultContractGroup> list();
}
