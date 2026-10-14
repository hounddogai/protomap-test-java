package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;
import java.util.Optional;

/** Keeps amortization rollups by code. */
public interface AmortizationRollupStore {
    Optional<AmortizationRollup> find(String code);

    void save(AmortizationRollup item);

    boolean remove(String code);

    List<AmortizationRollup> list();
}
