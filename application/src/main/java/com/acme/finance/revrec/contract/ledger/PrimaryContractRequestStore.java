package com.acme.finance.revrec.contract.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps primary contract requests by code. */
public interface PrimaryContractRequestStore {
    Optional<PrimaryContractRequest> find(String code);

    void save(PrimaryContractRequest item);

    boolean remove(String code);

    List<PrimaryContractRequest> list();
}
