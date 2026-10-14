package com.acme.finance.closeops.periodclose.variance;

import java.util.List;
import java.util.Optional;

/** Keeps period close policies by code. */
public interface PeriodClosePolicyStore {
    Optional<PeriodClosePolicy> find(String code);

    void save(PeriodClosePolicy item);

    boolean remove(String code);

    List<PeriodClosePolicy> list();
}
