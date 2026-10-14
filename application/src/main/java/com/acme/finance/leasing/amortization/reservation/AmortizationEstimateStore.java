package com.acme.finance.leasing.amortization.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps amortization estimates by code. */
public interface AmortizationEstimateStore {
    Optional<AmortizationEstimate> find(String code);

    void save(AmortizationEstimate item);

    boolean remove(String code);

    List<AmortizationEstimate> list();
}
