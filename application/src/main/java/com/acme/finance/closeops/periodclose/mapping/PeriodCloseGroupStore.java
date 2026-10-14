package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps period close groups by code. */
public interface PeriodCloseGroupStore {
    Optional<PeriodCloseGroup> find(String code);

    void save(PeriodCloseGroup item);

    boolean remove(String code);

    List<PeriodCloseGroup> list();
}
