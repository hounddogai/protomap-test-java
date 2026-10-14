package com.acme.finance.leasing.amortization.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps amortization baselines by code. */
public interface AmortizationBaselineStore {
    Optional<AmortizationBaseline> find(String code);

    void save(AmortizationBaseline item);

    boolean remove(String code);

    List<AmortizationBaseline> list();
}
