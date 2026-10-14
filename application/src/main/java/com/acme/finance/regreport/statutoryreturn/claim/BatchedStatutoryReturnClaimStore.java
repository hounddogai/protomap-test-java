package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;
import java.util.Optional;

/** Keeps batched statutory return claims by code. */
public interface BatchedStatutoryReturnClaimStore {
    Optional<BatchedStatutoryReturnClaim> find(String code);

    void save(BatchedStatutoryReturnClaim item);

    boolean remove(String code);

    List<BatchedStatutoryReturnClaim> list();
}
