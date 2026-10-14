package com.acme.finance.taxops.filing.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps global filing cycles by code. */
public interface GlobalFilingCycleStore {
    Optional<GlobalFilingCycle> find(String code);

    void save(GlobalFilingCycle item);

    boolean remove(String code);

    List<GlobalFilingCycle> list();
}
