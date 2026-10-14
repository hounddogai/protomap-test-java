package com.acme.finance.taxops.filing.claim;

import java.util.List;
import java.util.Optional;

/** Keeps filing claims by code. */
public interface FilingClaimStore {
    Optional<FilingClaim> find(String code);

    void save(FilingClaim item);

    boolean remove(String code);

    List<FilingClaim> list();
}
