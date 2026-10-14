package com.acme.finance.revrec.contract.review;

import java.util.List;
import java.util.Optional;

/** Keeps default contract requests by code. */
public interface DefaultContractRequestStore {
    Optional<DefaultContractRequest> find(String code);

    void save(DefaultContractRequest item);

    boolean remove(String code);

    List<DefaultContractRequest> list();
}
