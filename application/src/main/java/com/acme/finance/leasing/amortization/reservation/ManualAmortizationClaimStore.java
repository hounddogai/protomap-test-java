package com.acme.finance.leasing.amortization.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps manual amortization claims by code. */
public interface ManualAmortizationClaimStore {
    Optional<ManualAmortizationClaim> find(String code);

    void save(ManualAmortizationClaim item);

    boolean remove(String code);

    List<ManualAmortizationClaim> list();
}
