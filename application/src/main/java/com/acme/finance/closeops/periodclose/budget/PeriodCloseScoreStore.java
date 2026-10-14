package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Optional;

/** Keeps period close scores by code. */
public interface PeriodCloseScoreStore {
    Optional<PeriodCloseScore> find(String code);

    void save(PeriodCloseScore item);

    boolean remove(String code);

    List<PeriodCloseScore> list();
}
