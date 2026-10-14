package com.acme.finance.closeops.periodclose.window;

import java.util.List;
import java.util.Optional;

/** Keeps period close windows by code. */
public interface PeriodCloseWindowStore {
    Optional<PeriodCloseWindow> find(String code);

    void save(PeriodCloseWindow item);

    boolean remove(String code);

    List<PeriodCloseWindow> list();
}
