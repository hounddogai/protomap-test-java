package com.acme.finance.revrec.contract.window;

import java.util.List;
import java.util.Optional;

/** Keeps contract windows by code. */
public interface ContractWindowStore {
    Optional<ContractWindow> find(String code);

    void save(ContractWindow item);

    boolean remove(String code);

    List<ContractWindow> list();
}
