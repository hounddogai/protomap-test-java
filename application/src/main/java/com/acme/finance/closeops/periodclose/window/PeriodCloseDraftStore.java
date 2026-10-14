package com.acme.finance.closeops.periodclose.window;

import java.util.List;
import java.util.Optional;

/** Keeps period close drafts by code. */
public interface PeriodCloseDraftStore {
    Optional<PeriodCloseDraft> find(String code);

    void save(PeriodCloseDraft item);

    boolean remove(String code);

    List<PeriodCloseDraft> list();
}
