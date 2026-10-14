package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return claims by code. */
public interface StatutoryReturnClaimStore {
    Optional<StatutoryReturnClaim> find(String code);

    void save(StatutoryReturnClaim item);

    boolean remove(String code);

    List<StatutoryReturnClaim> list();
}
