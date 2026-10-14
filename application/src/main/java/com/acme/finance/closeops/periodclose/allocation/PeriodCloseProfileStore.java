package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps period close profiles by code. */
public interface PeriodCloseProfileStore {
    Optional<PeriodCloseProfile> find(String code);

    void save(PeriodCloseProfile item);

    boolean remove(String code);

    List<PeriodCloseProfile> list();
}
