package com.acme.finance.leasing.amortization.policy;

import java.util.List;
import java.util.Optional;

/** Keeps primary amortization cycles by code. */
public interface PrimaryAmortizationCycleStore {
    Optional<PrimaryAmortizationCycle> find(String code);

    void save(PrimaryAmortizationCycle item);

    boolean remove(String code);

    List<PrimaryAmortizationCycle> list();
}
