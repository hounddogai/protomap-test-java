package com.acme.finance.leasing.amortization.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps amortization cycles by code. */
public interface AmortizationCycleStore {
    Optional<AmortizationCycle> find(String code);

    void save(AmortizationCycle item);

    boolean remove(String code);

    List<AmortizationCycle> list();
}
