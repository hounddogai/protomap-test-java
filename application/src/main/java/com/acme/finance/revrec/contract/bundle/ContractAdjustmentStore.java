package com.acme.finance.revrec.contract.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps contract adjustments by code. */
public interface ContractAdjustmentStore {
    Optional<ContractAdjustment> find(String code);

    void save(ContractAdjustment item);

    boolean remove(String code);

    List<ContractAdjustment> list();
}
