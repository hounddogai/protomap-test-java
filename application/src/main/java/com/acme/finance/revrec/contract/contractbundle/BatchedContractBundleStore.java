package com.acme.finance.revrec.contract.contractbundle;

import java.util.List;
import java.util.Optional;

/** Keeps batched contract bundles by code. */
public interface BatchedContractBundleStore {
    Optional<BatchedContractBundle> find(String code);

    void save(BatchedContractBundle item);

    boolean remove(String code);

    List<BatchedContractBundle> list();
}
