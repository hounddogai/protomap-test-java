package com.acme.finance.closeops.periodclose.window;

import java.util.List;
import java.util.Optional;

/** Keeps period close exceptions by code. */
public interface PeriodCloseExceptionStore {
    Optional<PeriodCloseException> find(String code);

    void save(PeriodCloseException item);

    boolean remove(String code);

    List<PeriodCloseException> list();
}
