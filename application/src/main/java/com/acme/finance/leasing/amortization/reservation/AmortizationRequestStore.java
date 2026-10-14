package com.acme.finance.leasing.amortization.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps amortization requests by code. */
public interface AmortizationRequestStore {
    Optional<AmortizationRequest> find(String code);

    void save(AmortizationRequest item);

    boolean remove(String code);

    List<AmortizationRequest> list();
}
