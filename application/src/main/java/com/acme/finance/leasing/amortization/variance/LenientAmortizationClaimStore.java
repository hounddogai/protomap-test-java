package com.acme.finance.leasing.amortization.variance;

import java.util.List;
import java.util.Optional;

/** Keeps lenient amortization claims by code. */
public interface LenientAmortizationClaimStore {
    Optional<LenientAmortizationClaim> find(String code);

    void save(LenientAmortizationClaim item);

    boolean remove(String code);

    List<LenientAmortizationClaim> list();
}
