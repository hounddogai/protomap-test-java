package com.acme.finance.leasing.amortization.rule;

import java.util.List;
import java.util.Optional;

/** Keeps amortization claims by code. */
public interface AmortizationClaimStore {
    Optional<AmortizationClaim> find(String code);

    void save(AmortizationClaim item);

    boolean remove(String code);

    List<AmortizationClaim> list();
}
