package com.acme.finance.fpna.driver.claim;

import java.util.List;
import java.util.Optional;

/** Keeps lenient driver claims by code. */
public interface LenientDriverClaimStore {
    Optional<LenientDriverClaim> find(String code);

    void save(LenientDriverClaim item);

    boolean remove(String code);

    List<LenientDriverClaim> list();
}
