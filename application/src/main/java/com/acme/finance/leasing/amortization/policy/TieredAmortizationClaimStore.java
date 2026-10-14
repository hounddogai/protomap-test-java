package com.acme.finance.leasing.amortization.policy;

import java.util.List;
import java.util.Optional;

/** Keeps tiered amortization claims by code. */
public interface TieredAmortizationClaimStore {
    Optional<TieredAmortizationClaim> find(String code);

    void save(TieredAmortizationClaim item);

    boolean remove(String code);

    List<TieredAmortizationClaim> list();
}
