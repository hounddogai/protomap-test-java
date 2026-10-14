package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback withholding claims by code. */
public interface FallbackWithholdingClaimStore {
    Optional<FallbackWithholdingClaim> find(String code);

    void save(FallbackWithholdingClaim item);

    boolean remove(String code);

    List<FallbackWithholdingClaim> list();
}
