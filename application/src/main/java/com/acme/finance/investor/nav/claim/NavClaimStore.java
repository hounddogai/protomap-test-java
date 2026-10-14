package com.acme.finance.investor.nav.claim;

import java.util.List;
import java.util.Optional;

/** Keeps nav claims by code. */
public interface NavClaimStore {
    Optional<NavClaim> find(String code);

    void save(NavClaim item);

    boolean remove(String code);

    List<NavClaim> list();
}
