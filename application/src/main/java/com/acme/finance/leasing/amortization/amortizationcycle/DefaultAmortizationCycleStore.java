package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps default amortization cycles by code. */
public interface DefaultAmortizationCycleStore {
    Optional<DefaultAmortizationCycle> find(String code);

    void save(DefaultAmortizationCycle item);

    boolean remove(String code);

    List<DefaultAmortizationCycle> list();
}
