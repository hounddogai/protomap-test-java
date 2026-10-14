package com.acme.finance.taxops.filing.audit;

import java.util.List;
import java.util.Optional;

/** Keeps filing plans by code. */
public interface FilingPlanStore {
    Optional<FilingPlan> find(String code);

    void save(FilingPlan item);

    boolean remove(String code);

    List<FilingPlan> list();
}
