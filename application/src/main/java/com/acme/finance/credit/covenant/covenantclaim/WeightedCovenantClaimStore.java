package com.acme.finance.credit.covenant.covenantclaim;

import java.util.List;
import java.util.Optional;

/** Keeps weighted covenant claims by code. */
public interface WeightedCovenantClaimStore {
    Optional<WeightedCovenantClaim> find(String code);

    void save(WeightedCovenantClaim item);

    boolean remove(String code);

    List<WeightedCovenantClaim> list();
}
