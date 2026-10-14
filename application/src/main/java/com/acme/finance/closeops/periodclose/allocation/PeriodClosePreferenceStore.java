package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps period close preferences by code. */
public interface PeriodClosePreferenceStore {
    Optional<PeriodClosePreference> find(String code);

    void save(PeriodClosePreference item);

    boolean remove(String code);

    List<PeriodClosePreference> list();
}
